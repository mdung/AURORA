package com.aurora.bank.payment;

import com.aurora.bank.account.BankAccount;
import com.aurora.bank.account.BankAccountRepository;
import com.aurora.bank.approval.ApprovalPolicy;
import com.aurora.bank.approval.ApprovalPolicyRepository;
import com.aurora.bank.approval.ApprovalRequest;
import com.aurora.bank.approval.ApprovalRepository;
import com.aurora.bank.audit.AuditService;
import com.aurora.bank.identity.User;
import com.aurora.bank.notification.BrevoEmailService;
import com.aurora.bank.notification.NotificationService;
import com.aurora.bank.shared.MoneyUtils;
import com.aurora.bank.transaction.LedgerEntry;
import com.aurora.bank.transaction.LedgerTransaction;
import com.aurora.bank.transaction.LedgerTransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BankAccountRepository accountRepository;
    private final LedgerTransactionRepository transactionRepository;
    private final ApprovalRepository approvalRepository;
    private final ApprovalPolicyRepository approvalPolicyRepository;
    private final NotificationService notificationService;
    private final BrevoEmailService emailService;
    private final AuditService auditService;

    public PaymentService(
            PaymentRepository paymentRepository,
            BankAccountRepository accountRepository,
            LedgerTransactionRepository transactionRepository,
            ApprovalRepository approvalRepository,
            ApprovalPolicyRepository approvalPolicyRepository,
            NotificationService notificationService,
            BrevoEmailService emailService,
            AuditService auditService
    ) {
        this.paymentRepository = paymentRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.approvalRepository = approvalRepository;
        this.approvalPolicyRepository = approvalPolicyRepository;
        this.notificationService = notificationService;
        this.emailService = emailService;
        this.auditService = auditService;
    }

    @Transactional
    public Payment createPayment(Payment payment, User makerUser) {
        BankAccount sourceAccount = accountRepository.findByAccountNumber(payment.getSourceAccountNumber())
                .orElseThrow(() -> new IllegalArgumentException("Source account not found: " + payment.getSourceAccountNumber()));

        BigDecimal totalAmountNeeded = payment.getAmount().add(payment.getFeeAmount() != null ? payment.getFeeAmount() : BigDecimal.ZERO);
        if (!MoneyUtils.isGreaterThanOrEqual(sourceAccount.getAvailableBalance(), totalAmountNeeded)) {
            throw new IllegalArgumentException("Insufficient available balance in account " + payment.getSourceAccountNumber());
        }

        payment.setPaymentReference("PAY-" + System.currentTimeMillis() % 10000000);
        payment.setMakerUserId(makerUser.getId());
        payment.setLegalEntityId(sourceAccount.getLegalEntity().getId());
        payment.setCurrency(sourceAccount.getCurrency());

        // Check if approval policy applies (e.g. amount > 100,000,000 VND or 5,000 USD)
        boolean requiresApproval = payment.getAmount().compareTo(new BigDecimal("100000000")) >= 0
                || (payment.getCurrency() != null && payment.getCurrency().name().equals("USD") && payment.getAmount().compareTo(new BigDecimal("5000")) >= 0);

        if (requiresApproval) {
            payment.setStatus(Payment.PaymentStatus.PENDING_APPROVAL);
            Payment saved = paymentRepository.save(payment);

            ApprovalRequest approval = new ApprovalRequest(
                    "PAYMENT",
                    saved.getId(),
                    saved.getPaymentReference(),
                    saved.getAmount(),
                    saved.getCurrency(),
                    makerUser.getId(),
                    makerUser.getFullName(),
                    "PAYMENT_APPROVER"
            );
            approvalRepository.save(approval);

            notificationService.notifyUser(makerUser.getId(), "Payment Pending Approval",
                    "Payment " + saved.getPaymentReference() + " for " + saved.getAmount() + " " + saved.getCurrency() + " submitted for approval.",
                    "PAYMENT", "/approvals");

            auditService.log(makerUser.getId(), "PAYMENT_SUBMITTED", "Payment", saved.getId().toString(), "Payment submitted pending approval");
            emailService.sendPaymentSubmittedEmail(makerUser.getEmail(), makerUser.getFullName(), saved.getPaymentReference(), saved.getAmount() + " " + saved.getCurrency());

            return saved;
        } else {
            payment.setStatus(Payment.PaymentStatus.APPROVED);
            Payment saved = paymentRepository.save(payment);
            executePaymentTransaction(saved, makerUser.getId());
            return saved;
        }
    }

    @Transactional
    public void executePaymentTransaction(Payment payment, Long executorUserId) {
        BankAccount sourceAccount = accountRepository.findByAccountNumber(payment.getSourceAccountNumber())
                .orElseThrow(() -> new IllegalArgumentException("Source account not found: " + payment.getSourceAccountNumber()));

        BigDecimal totalAmountNeeded = payment.getAmount().add(payment.getFeeAmount() != null ? payment.getFeeAmount() : BigDecimal.ZERO);
        sourceAccount.setAvailableBalance(sourceAccount.getAvailableBalance().subtract(totalAmountNeeded));
        sourceAccount.setLedgerBalance(sourceAccount.getLedgerBalance().subtract(totalAmountNeeded));
        accountRepository.save(sourceAccount);

        // Credit destination account if local
        accountRepository.findByAccountNumber(payment.getBeneficiaryAccountNumber()).ifPresent(destAccount -> {
            destAccount.setAvailableBalance(destAccount.getAvailableBalance().add(payment.getAmount()));
            destAccount.setLedgerBalance(destAccount.getLedgerBalance().add(payment.getAmount()));
            accountRepository.save(destAccount);
        });

        // Double-entry ledger transaction
        LedgerTransaction txn = new LedgerTransaction(
                "TXN-" + System.currentTimeMillis() % 10000000,
                payment.getPaymentReference(),
                "Payment to " + payment.getBeneficiaryName() + " - " + payment.getPaymentPurpose(),
                payment.getCurrency(),
                payment.getAmount()
        );

        LedgerEntry debitEntry = new LedgerEntry(
                sourceAccount.getAccountNumber(),
                LedgerEntry.EntryType.DEBIT,
                payment.getAmount(),
                payment.getBeneficiaryName(),
                payment.getBeneficiaryAccountNumber()
        );
        LedgerEntry creditEntry = new LedgerEntry(
                payment.getBeneficiaryAccountNumber(),
                LedgerEntry.EntryType.CREDIT,
                payment.getAmount(),
                sourceAccount.getLegalEntity().getName(),
                sourceAccount.getAccountNumber()
        );

        txn.addEntry(debitEntry);
        txn.addEntry(creditEntry);
        transactionRepository.save(txn);

        payment.setStatus(Payment.PaymentStatus.COMPLETED);
        payment.setCompletedAt(Instant.now());
        paymentRepository.save(payment);

        auditService.log(executorUserId, "PAYMENT_EXECUTED", "Payment", payment.getId().toString(), "Payment completed successfully");
    }
}
