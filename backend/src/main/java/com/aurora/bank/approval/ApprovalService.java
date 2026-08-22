package com.aurora.bank.approval;

import com.aurora.bank.audit.AuditService;
import com.aurora.bank.identity.User;
import com.aurora.bank.identity.UserRepository;
import com.aurora.bank.notification.BrevoEmailService;
import com.aurora.bank.notification.NotificationService;
import com.aurora.bank.payment.Payment;
import com.aurora.bank.payment.PaymentRepository;
import com.aurora.bank.payment.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class ApprovalService {

    private final ApprovalRepository approvalRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentService paymentService;
    private final NotificationService notificationService;
    private final BrevoEmailService emailService;
    private final AuditService auditService;
    private final UserRepository userRepository;

    public ApprovalService(
            ApprovalRepository approvalRepository,
            PaymentRepository paymentRepository,
            PaymentService paymentService,
            NotificationService notificationService,
            BrevoEmailService emailService,
            AuditService auditService,
            UserRepository userRepository
    ) {
        this.approvalRepository = approvalRepository;
        this.paymentRepository = paymentRepository;
        this.paymentService = paymentService;
        this.notificationService = notificationService;
        this.emailService = emailService;
        this.auditService = auditService;
        this.userRepository = userRepository;
    }

    public List<ApprovalRequest> getPendingApprovals() {
        return approvalRepository.findByStatusOrderByCreatedAtDesc(ApprovalRequest.Status.PENDING);
    }

    @Transactional
    public ApprovalRequest approveRequest(Long approvalId, User approverUser, String comments) {
        ApprovalRequest request = approvalRepository.findById(approvalId)
                .orElseThrow(() -> new IllegalArgumentException("Approval request not found: " + approvalId));

        if (request.getStatus() != ApprovalRequest.Status.PENDING) {
            throw new IllegalArgumentException("Approval request is already " + request.getStatus());
        }

        // SEGREGATION OF DUTIES (SoD) CHECK
        if (request.getRequesterUserId().equals(approverUser.getId())) {
            throw new IllegalArgumentException("Segregation of Duties Violation: Maker cannot approve their own transaction.");
        }

        request.setStatus(ApprovalRequest.Status.APPROVED);
        request.setCurrentApproverUserId(approverUser.getId());
        request.setComments(comments);
        request.setUpdatedAt(Instant.now());
        ApprovalRequest updated = approvalRepository.save(request);

        if ("PAYMENT".equals(request.getRequestType())) {
            paymentRepository.findById(request.getTargetResourceId()).ifPresent(payment -> {
                payment.setApproverUserId(approverUser.getId());
                paymentService.executePaymentTransaction(payment, approverUser.getId());

                userRepository.findById(request.getRequesterUserId()).ifPresent(maker -> {
                    emailService.sendPaymentApprovedEmail(maker.getEmail(), maker.getFullName(), payment.getPaymentReference(), payment.getAmount() + " " + payment.getCurrency());
                    notificationService.notifyUser(maker.getId(), "Payment Approved",
                            "Payment " + payment.getPaymentReference() + " has been approved by " + approverUser.getFullName(),
                            "PAYMENT", "/payments");
                });
            });
        }

        auditService.log(approverUser.getId(), "APPROVAL_GRANTED", "ApprovalRequest", approvalId.toString(), "Approved " + request.getRequestType() + " request " + request.getTargetReference());
        return updated;
    }

    @Transactional
    public ApprovalRequest rejectRequest(Long approvalId, User approverUser, String comments) {
        ApprovalRequest request = approvalRepository.findById(approvalId)
                .orElseThrow(() -> new IllegalArgumentException("Approval request not found: " + approvalId));

        if (request.getStatus() != ApprovalRequest.Status.PENDING) {
            throw new IllegalArgumentException("Approval request is already " + request.getStatus());
        }

        request.setStatus(ApprovalRequest.Status.REJECTED);
        request.setCurrentApproverUserId(approverUser.getId());
        request.setComments(comments);
        request.setUpdatedAt(Instant.now());
        ApprovalRequest updated = approvalRepository.save(request);

        if ("PAYMENT".equals(request.getRequestType())) {
            paymentRepository.findById(request.getTargetResourceId()).ifPresent(payment -> {
                payment.setStatus(Payment.PaymentStatus.REJECTED);
                paymentRepository.save(payment);

                userRepository.findById(request.getRequesterUserId()).ifPresent(maker -> {
                    notificationService.notifyUser(maker.getId(), "Payment Rejected",
                            "Payment " + payment.getPaymentReference() + " was rejected by " + approverUser.getFullName() + ". Reason: " + comments,
                            "PAYMENT", "/payments");
                });
            });
        }

        auditService.log(approverUser.getId(), "APPROVAL_REJECTED", "ApprovalRequest", approvalId.toString(), "Rejected request " + request.getTargetReference());
        return updated;
    }
}
