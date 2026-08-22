package com.aurora.bank.seed;

import com.aurora.bank.account.BankAccount;
import com.aurora.bank.account.BankAccountRepository;

import com.aurora.bank.approval.ApprovalRepository;
import com.aurora.bank.approval.ApprovalRequest;

import com.aurora.bank.beneficiary.Beneficiary;
import com.aurora.bank.beneficiary.BeneficiaryRepository;

import com.aurora.bank.collection.Collection;
import com.aurora.bank.collection.CollectionRepository;
import com.aurora.bank.collection.Invoice;
import com.aurora.bank.collection.InvoiceRepository;
import com.aurora.bank.collection.VirtualAccount;
import com.aurora.bank.collection.VirtualAccountRepository;

import com.aurora.bank.entitlement.Role;
import com.aurora.bank.entitlement.RoleRepository;

import com.aurora.bank.fx.FxDeal;
import com.aurora.bank.fx.FxDealRepository;
import com.aurora.bank.fx.FxRate;
import com.aurora.bank.fx.FxRateRepository;

import com.aurora.bank.identity.User;
import com.aurora.bank.identity.UserRepository;

import com.aurora.bank.investment.InvestmentRepository;
import com.aurora.bank.investment.TreasuryInvestment;

import com.aurora.bank.lending.CreditFacility;
import com.aurora.bank.lending.CreditFacilityRepository;
import com.aurora.bank.lending.LoanAccount;
import com.aurora.bank.lending.LoanAccountRepository;

import com.aurora.bank.notification.Notification;
import com.aurora.bank.notification.NotificationRepository;

import com.aurora.bank.organization.CorporateGroup;
import com.aurora.bank.organization.CorporateGroupRepository;
import com.aurora.bank.organization.LegalEntity;
import com.aurora.bank.organization.LegalEntityRepository;

import com.aurora.bank.payment.Payment;
import com.aurora.bank.payment.PaymentRepository;

import com.aurora.bank.reconciliation.ReconciliationRecord;
import com.aurora.bank.reconciliation.ReconciliationRepository;

import com.aurora.bank.shared.Currency;

import com.aurora.bank.tradefinance.LetterOfCredit;
import com.aurora.bank.tradefinance.LetterOfCreditRepository;

import com.aurora.bank.transaction.LedgerEntry;
import com.aurora.bank.transaction.LedgerTransaction;
import com.aurora.bank.transaction.LedgerTransactionRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DatabaseSeeder.class);

    private final CorporateGroupRepository corporateGroupRepository;
    private final LegalEntityRepository legalEntityRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final BankAccountRepository bankAccountRepository;
    private final BeneficiaryRepository beneficiaryRepository;
    private final PaymentRepository paymentRepository;
    private final ApprovalRepository approvalRepository;
    private final LedgerTransactionRepository ledgerTransactionRepository;
    private final VirtualAccountRepository virtualAccountRepository;
    private final InvoiceRepository invoiceRepository;
    private final CollectionRepository collectionRepository;
    private final ReconciliationRepository reconciliationRepository;
    private final FxRateRepository fxRateRepository;
    private final FxDealRepository fxDealRepository;
    private final CreditFacilityRepository creditFacilityRepository;
    private final LoanAccountRepository loanAccountRepository;
    private final InvestmentRepository investmentRepository;
    private final LetterOfCreditRepository letterOfCreditRepository;
    private final NotificationRepository notificationRepository;
    private final PasswordEncoder passwordEncoder;

    public DatabaseSeeder(
            CorporateGroupRepository corporateGroupRepository,
            LegalEntityRepository legalEntityRepository,
            RoleRepository roleRepository,
            UserRepository userRepository,
            BankAccountRepository bankAccountRepository,
            BeneficiaryRepository beneficiaryRepository,
            PaymentRepository paymentRepository,
            ApprovalRepository approvalRepository,
            LedgerTransactionRepository ledgerTransactionRepository,
            VirtualAccountRepository virtualAccountRepository,
            InvoiceRepository invoiceRepository,
            CollectionRepository collectionRepository,
            ReconciliationRepository reconciliationRepository,
            FxRateRepository fxRateRepository,
            FxDealRepository fxDealRepository,
            CreditFacilityRepository creditFacilityRepository,
            LoanAccountRepository loanAccountRepository,
            InvestmentRepository investmentRepository,
            LetterOfCreditRepository letterOfCreditRepository,
            NotificationRepository notificationRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.corporateGroupRepository = corporateGroupRepository;
        this.legalEntityRepository = legalEntityRepository;
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.bankAccountRepository = bankAccountRepository;
        this.beneficiaryRepository = beneficiaryRepository;
        this.paymentRepository = paymentRepository;
        this.approvalRepository = approvalRepository;
        this.ledgerTransactionRepository = ledgerTransactionRepository;
        this.virtualAccountRepository = virtualAccountRepository;
        this.invoiceRepository = invoiceRepository;
        this.collectionRepository = collectionRepository;
        this.reconciliationRepository = reconciliationRepository;
        this.fxRateRepository = fxRateRepository;
        this.fxDealRepository = fxDealRepository;
        this.creditFacilityRepository = creditFacilityRepository;
        this.loanAccountRepository = loanAccountRepository;
        this.investmentRepository = investmentRepository;
        this.letterOfCreditRepository = letterOfCreditRepository;
        this.notificationRepository = notificationRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Seeding AURORA Corporate Banking OS database with comprehensive enterprise dataset...");

        // 1. Roles & 32 Permissions
        Set<String> allPerms = Set.of(
                "PAYMENT_CREATE", "PAYMENT_APPROVE", "PAYMENT_VIEW", "ACCOUNT_VIEW", "ACCOUNT_MANAGE",
                "RECONCILE_EXECUTE", "FX_TRADE", "FX_VIEW", "INVESTMENT_MANAGE", "LENDING_VIEW", "LC_ISSUE",
                "LC_VIEW", "AUDIT_VIEW", "USER_MANAGE", "ROLE_MANAGE", "FEATURE_TOGGLE", "COLLECTION_MANAGE",
                "REPORT_EXPORT", "SWEEP_MANAGE", "RISK_VIEW", "BENEFICIARY_CREATE", "BENEFICIARY_APPROVE",
                "WEBHOOK_MANAGE", "OPERATIONS_EXECUTE", "CREDIT_MANAGE", "DEBT_MANAGE", "CALENDAR_VIEW",
                "SECURITY_MANAGE", "STATEMENT_DOWNLOAD", "SESSION_REVOKE", "MFA_OVERRIDE", "SYS_ADMIN"
        );

        List<String> roleNames = List.of(
                "GROUP_CFO", "TREASURER", "ACCOUNTANT", "APPROVER", "ADMIN",
                "AUDITOR", "BANK_OPERATOR", "CASH_MANAGER", "COMPLIANCE_OFFICER", "PAYROLL_SPECIALIST", "RISK_MANAGER"
        );

        Map<String, Role> roleMap = new HashMap<>();
        for (String rName : roleNames) {
            Role r = roleRepository.findByName(rName).orElseGet(() -> {
                Role newR = new Role(rName, "Role for " + rName, allPerms);
                return roleRepository.save(newR);
            });
            roleMap.put(rName, r);
        }

        // 2. Corporate Group & Legal Entities
        CorporateGroup group = corporateGroupRepository.findByCode("GRP-AURORA-001")
                .orElseGet(() -> corporateGroupRepository.save(new CorporateGroup("GRP-AURORA-001", "Aurora Group Holdings", "0109988776", "Vietnam")));

        LegalEntity vnEntity = legalEntityRepository.findByCode("VN01")
                .orElseGet(() -> legalEntityRepository.save(new LegalEntity(group, "VN01", "Aurora Vietnam Ltd", "0109988776-001", "Vietnam", Currency.VND.name())));
        LegalEntity sgEntity = legalEntityRepository.findByCode("SG02")
                .orElseGet(() -> legalEntityRepository.save(new LegalEntity(group, "SG02", "Aurora Singapore Pte Ltd", "2021009988H", "Singapore", Currency.USD.name())));
        LegalEntity euEntity = legalEntityRepository.findByCode("EU03")
                .orElseGet(() -> legalEntityRepository.save(new LegalEntity(group, "EU03", "Aurora Europe GmbH", "DE998877665", "Germany", Currency.EUR.name())));

        // 3. 16+ Users (Demo password: Demo@123456)
        String pwd = passwordEncoder.encode("Demo@123456");
        List<User> seededUsers = new ArrayList<>();

        String[][] userData = {
                {"cfo@aurora-demo.com", "cfo", "Minh Tran", "Group CFO", "GROUP_CFO"},
                {"treasurer@aurora-demo.com", "treasurer", "Alex Rivera", "Head of Treasury", "TREASURER"},
                {"accountant@aurora-demo.com", "accountant", "Dung Nguyen", "Senior Accountant (Maker)", "ACCOUNTANT"},
                {"approver@aurora-demo.com", "approver", "Lan Tran", "VP Corporate Finance (Checker)", "APPROVER"},
                {"admin@aurora-demo.com", "admin", "System Admin", "IT Director", "ADMIN"},
                {"auditor@aurora-demo.com", "auditor", "Sarah Jenkins", "Internal Auditor", "AUDITOR"},
                {"bank_operator@aurora-demo.com", "bank_operator", "David Chen", "Bank Operations Lead", "BANK_OPERATOR"},
                {"cash_manager@aurora-demo.com", "cash_manager", "Huan Vo", "Liquidity Manager", "CASH_MANAGER"},
                {"compliance_officer@aurora-demo.com", "compliance_officer", "Emma Watson", "Compliance Chief", "COMPLIANCE_OFFICER"},
                {"treasury_analyst@aurora-demo.com", "treasury_analyst", "Kenji Sato", "FX Analyst", "TREASURER"},
                {"payroll_specialist@aurora-demo.com", "payroll_specialist", "Mai Pham", "Global Payroll Admin", "PAYROLL_SPECIALIST"},
                {"risk_manager@aurora-demo.com", "risk_manager", "Michael Vance", "Risk Officer", "RISK_MANAGER"},
                {"trader_us@aurora-demo.com", "trader_us", "John Sterling", "US Dollar Desk Trader", "TREASURER"},
                {"accountant_eu@aurora-demo.com", "accountant_eu", "Hans Weber", "European Accountant", "ACCOUNTANT"},
                {"controller_sg@aurora-demo.com", "controller_sg", "Grace Tan", "APAC Financial Controller", "APPROVER"},
                {"operations_lead@aurora-demo.com", "operations_lead", "Robert Ford", "Payment Clearing Lead", "BANK_OPERATOR"}
        };

        for (String[] u : userData) {
            User user = userRepository.findByEmail(u[0]).map(existing -> {
                existing.setPasswordHash(pwd);
                return userRepository.save(existing);
            }).orElseGet(() -> {
                User nu = new User(u[0], u[1], pwd, u[2], u[3], vnEntity);
                nu.getRoles().add(roleMap.get(u[4]));
                return userRepository.save(nu);
            });
            seededUsers.add(user);
        }

        User makerUser = seededUsers.get(2);   // accountant

        // 4. 16+ Bank Accounts
        List<BankAccount> seededAccounts = new ArrayList<>();
        Object[][] accData = {
                {"VN00100188", "Master Operating VND Account", Currency.VND, vnEntity, new BigDecimal("125450000000.00")},
                {"VN00100199", "Payroll Disbursal Account", Currency.VND, vnEntity, new BigDecimal("18500000000.00")},
                {"VN00100200", "Tax & Customs Reserve Account", Currency.VND, vnEntity, new BigDecimal("8200000000.00")},
                {"VN00100201", "Receivables Clearing Account", Currency.VND, vnEntity, new BigDecimal("6300000000.00")},
                {"SG90081122", "Master Treasury USD Account", Currency.USD, sgEntity, new BigDecimal("4850000.00")},
                {"SG90081133", "APAC Revenue Collection USD", Currency.USD, sgEntity, new BigDecimal("2100000.00")},
                {"SG90081144", "Singapore Dollar SGD Operating", Currency.SGD, sgEntity, new BigDecimal("1500000.00")},
                {"SG90081155", "JPY Hedging Liquidity Account", Currency.JPY, sgEntity, new BigDecimal("450000000.00")},
                {"DE75500800", "European Master EUR Account", Currency.EUR, euEntity, new BigDecimal("1420000.00")},
                {"DE75500811", "German VAT Reserve EUR", Currency.EUR, euEntity, new BigDecimal("350000.00")},
                {"DE75500822", "London Sterling GBP Account", Currency.GBP, euEntity, new BigDecimal("890000.00")},
                {"DE75500833", "Swiss Franc CHF Treasury", Currency.EUR, euEntity, new BigDecimal("620000.00")},
                {"CN88900111", "Shanghai Renminbi CNY Account", Currency.CNY, vnEntity, new BigDecimal("12500000.00")},
                {"AU55400222", "Sydney Australian Dollar AUD", Currency.AUD, sgEntity, new BigDecimal("980000.00")},
                {"VN00100300", "Escrow Contract Account", Currency.VND, vnEntity, new BigDecimal("5000000000.00")},
                {"SG90081166", "Trade Finance LC Cash Margin", Currency.USD, sgEntity, new BigDecimal("1200000.00")}
        };

        for (Object[] acc : accData) {
            BankAccount bAcc = bankAccountRepository.findByAccountNumber((String) acc[0]).orElseGet(() -> {
                BankAccount ba = new BankAccount(
                        (String) acc[0],
                        "IBAN-" + acc[0],
                        (String) acc[1],
                        (Currency) acc[2],
                        BankAccount.AccountType.CURRENT,
                        (LegalEntity) acc[3],
                        (BigDecimal) acc[4],
                        (BigDecimal) acc[4]
                );
                ba.setBranchName("Global Enterprise Banking Center");
                return bankAccountRepository.save(ba);
            });
            seededAccounts.add(bAcc);
        }

        // 5. 42+ Beneficiaries
        List<String> vendorNames = List.of(
                "Siemens Industrial AG", "Apple Asia Operations", "Saigon Logistics JSC", "Tokyo Trading Corp",
                "DBS Treasury Services", "Samsung Electronics Vietnam", "Intel Products Vietnam", "Bosch GmbH",
                "BASF Chemical Corp", "Schneider Electric SE", "LG Display Vietnam", "Foxconn Industrial",
                "Hitachi Global Logistics", "Mitsubishi Motors Vietnam", "Toyota Tsusho Asia", "Standard Chartered Custody",
                "HSBC Global Markets", "Citibank International", "JPMorgan Chase Trade", "BNP Paribas Security",
                "PetroVietnam Trading", "VinFast Commercial", "Masan Consumer Corp", "Hoa Phat Steel JSC",
                "FPT Software Corp", "Viettel Telecom International", "Vietjet Air Supply", "Vingroup Holdings",
                "General Electric Asia", "Honeywell Systems", "Cisco Systems VN", "Oracle Asia Pacific",
                "SAP Southeast Asia", "Microsoft Singapore", "IBM Global Services", "Dell International",
                "HP Enterprise VN", "FedEx Express Vietnam", "DHL Global Forwarding", "Maersk Line Logistics",
                "Kuehne+Nagel Logistics", "Schenker Freight Corp"
        );

        for (int i = 0; i < vendorNames.size(); i++) {
            final String vName = vendorNames.get(i);
            final String accNum = "BEN-ACC-" + (1000 + i);
            final int index = i;
            if (beneficiaryRepository.findByAccountNumber(accNum).isEmpty()) {
                Beneficiary b = new Beneficiary(
                        vName, accNum, "Global Correspondent Bank " + (index % 5 + 1),
                        "CORPWW" + (10 + index), "Singapore", Currency.USD, "Commercial Vendor Payment", vnEntity.getId()
                );
                b.setStatus(index % 5 == 0 ? Beneficiary.BeneficiaryStatus.PENDING_APPROVAL : Beneficiary.BeneficiaryStatus.ACTIVE);
                beneficiaryRepository.save(b);
            }
        }

        // 6. 105+ Payments & 22+ Approvals
        log.info("Generating 105+ Payments and 22+ Approval Requests...");
        for (int i = 1; i <= 105; i++) {
            String payRef = String.format("PAY-2026-%06d", i);
            if (paymentRepository.findByPaymentReference(payRef).isEmpty()) {
                BigDecimal amt = new BigDecimal(5000000 + (i * 1250000));
                Payment.PaymentStatus pStatus = (i % 4 == 0) ? Payment.PaymentStatus.PENDING_APPROVAL : (i % 7 == 0) ? Payment.PaymentStatus.REJECTED : Payment.PaymentStatus.COMPLETED;

                Payment p = new Payment();
                p.setPaymentReference(payRef);
                p.setPaymentType(Payment.PaymentType.DOMESTIC);
                p.setSourceAccountNumber("VN00100188");
                p.setBeneficiaryName(vendorNames.get(i % vendorNames.size()));
                p.setBeneficiaryAccountNumber("BEN-ACC-" + (1000 + (i % 40)));
                p.setAmount(amt);
                p.setCurrency(Currency.VND);
                p.setMakerUserId(makerUser.getId());
                p.setStatus(pStatus);
                p.setPaymentPurpose("Corporate Invoice & Settlement Reference #" + (8000 + i));
                paymentRepository.save(p);

                if (i <= 22) {
                    ApprovalRequest ar = new ApprovalRequest(
                            "PAYMENT", p.getId(), p.getPaymentReference(), amt, Currency.VND, makerUser.getId(), makerUser.getFullName(), "ROLE_APPROVER"
                    );
                    ar.setStatus(pStatus == Payment.PaymentStatus.COMPLETED ? ApprovalRequest.Status.APPROVED : pStatus == Payment.PaymentStatus.REJECTED ? ApprovalRequest.Status.REJECTED : ApprovalRequest.Status.PENDING);
                    ar.setComments("Automated threshold evaluation policy requirement #" + i);
                    approvalRepository.save(ar);
                }
            }
        }

        // 7. 1,050+ Ledger Transactions & Entries
        log.info("Generating 1,050+ Double-Entry Ledger Transactions...");
        Instant now = Instant.now();
        List<LedgerTransaction> txBatch = new ArrayList<>();

        for (int i = 1; i <= 1050; i++) {
            String txRef = String.format("TXN-2026-%06d", i);
            if (ledgerTransactionRepository.findByTransactionRef(txRef).isEmpty()) {
                BigDecimal txAmt = new BigDecimal(1000000 + (i * 50000));
                LedgerTransaction lt = new LedgerTransaction(
                        txRef,
                        "PAY-2026-" + String.format("%06d", (i % 105) + 1),
                        "Double-Entry Settlement: " + vendorNames.get(i % vendorNames.size()),
                        Currency.VND,
                        txAmt
                );
                lt.setTimestamp(now.minus((1050 - i) * 4, ChronoUnit.HOURS));

                LedgerEntry debit = new LedgerEntry("VN00100188", LedgerEntry.EntryType.DEBIT, txAmt, vendorNames.get(i % vendorNames.size()), "BEN-ACC-" + (1000 + (i % 40)));
                LedgerEntry credit = new LedgerEntry("BEN-ACC-" + (1000 + (i % 40)), LedgerEntry.EntryType.CREDIT, txAmt, "Aurora Vietnam Ltd", "VN00100188");

                lt.addEntry(debit);
                lt.addEntry(credit);
                txBatch.add(lt);
            }
        }
        ledgerTransactionRepository.saveAll(txBatch);

        // 8. 105+ User Notifications
        log.info("Generating 105+ User Notifications...");
        for (int i = 1; i <= 105; i++) {
            Notification n = new Notification(
                    makerUser.getId(),
                    "Transaction Notification #" + i,
                    "Payment PAY-2026-" + String.format("%06d", (i % 105) + 1) + " has been processed successfully.",
                    "PAYMENT",
                    "/payments"
            );
            n.setReadStatus(i % 2 == 0);
            notificationRepository.save(n);
        }

        // 9. 52+ Virtual Accounts, Collections & Invoices
        log.info("Generating 52+ Invoices, Virtual Accounts & Collections...");
        Instant thirtyDays = Instant.now().plus(30, ChronoUnit.DAYS);
        for (int i = 1; i <= 52; i++) {
            final int index = i;
            String vaNum = String.format("VA-VN-900%03d", i);
            String invNum = String.format("INV-2026-%04d", i);
            String colRef = String.format("COL-2026-%04d", i);

            if (virtualAccountRepository.findByVirtualAccountNumber(vaNum).isEmpty()) {
                virtualAccountRepository.save(new VirtualAccount(vaNum, "VN00100188", "Customer " + vendorNames.get(index % vendorNames.size()), "CUST-" + (500 + index)));
            }

            Invoice.Status invStatus = (i % 3 == 0) ? Invoice.Status.PAID : (i % 3 == 1) ? Invoice.Status.PARTIALLY_PAID : Invoice.Status.UNPAID;

            if (invoiceRepository.findByInvoiceNumber(invNum).isEmpty()) {
                Invoice inv = new Invoice(invNum, "Customer " + vendorNames.get(index % vendorNames.size()), vaNum, new BigDecimal(25000000 + (index * 1000000)), Currency.VND, thirtyDays);
                inv.setStatus(invStatus);
                invoiceRepository.save(inv);
            }

            if (collectionRepository.findByCollectionRef(colRef).isEmpty()) {
                collectionRepository.save(new Collection(colRef, vaNum, "Customer " + vendorNames.get(index % vendorNames.size()), new BigDecimal(25000000 + (index * 1000000)), Currency.VND, "PAY-REF-" + index, invNum));
            }
        }

        // 10. 32+ Reconciliation Audit Records
        for (int i = 1; i <= 32; i++) {
            String txRef = String.format("TXN-2026-%06d", i);
            String invNum = String.format("INV-2026-%04d", (i % 50) + 1);
            ReconciliationRecord.MatchStatus matchStat = (i % 5 == 0) ? ReconciliationRecord.MatchStatus.PARTIAL_MATCH : ReconciliationRecord.MatchStatus.MATCHED;
            reconciliationRepository.save(new ReconciliationRecord(
                    txRef, invNum, "VA-VN-900001", new BigDecimal("50000000.00"), Currency.VND, matchStat, 98.5, "Automated high-confidence ML reconciliation match"
            ));
        }

        // 11. 12+ FX Deals & FX Ticker Rates
        fxRateRepository.save(new FxRate("USD/VND", Currency.USD, Currency.VND, new BigDecimal("25440.00"), new BigDecimal("25460.00"), new BigDecimal("25450.00"), "+0.15%"));
        fxRateRepository.save(new FxRate("EUR/VND", Currency.EUR, Currency.VND, new BigDecimal("27600.00"), new BigDecimal("27630.00"), new BigDecimal("27615.00"), "-0.08%"));

        for (int i = 1; i <= 12; i++) {
            final int index = i;
            String dealRef = String.format("FX-2026-%06d", i);
            if (fxDealRepository.findByDealReference(dealRef).isEmpty()) {
                fxDealRepository.save(new FxDeal(dealRef, FxDeal.DealType.SPOT, Currency.USD, new BigDecimal(100000 + index * 50000), Currency.VND, new BigDecimal((100000 + index * 50000) * 25450), new BigDecimal("25450.00"), thirtyDays));
            }
        }

        // 12. 6+ Credit Facilities & Loan Accounts
        for (int i = 1; i <= 6; i++) {
            final int index = i;
            String facNum = String.format("FAC-USD-00%d", i);
            if (creditFacilityRepository.findByFacilityNumber(facNum).isEmpty()) {
                creditFacilityRepository.save(new CreditFacility(facNum, "Revolving Credit Line", new BigDecimal("10000000.00"), new BigDecimal("3500000.00"), Currency.USD, new BigDecimal("5.25"), Instant.now().plus(365, ChronoUnit.DAYS)));
            }

            String loanNum = String.format("LOAN-USD-00%d", i);
            if (loanAccountRepository.findByLoanNumber(loanNum).isEmpty()) {
                loanAccountRepository.save(new LoanAccount(loanNum, facNum, "Working Capital Loan", new BigDecimal("1000000.00"), new BigDecimal("950000.00"), Currency.USD, new BigDecimal("4.85"), Instant.now().plus(30, ChronoUnit.DAYS), new BigDecimal("15000.00"), Instant.now().plus(365, ChronoUnit.DAYS)));
            }
        }

        // 13. 12+ Treasury Investments
        for (int i = 1; i <= 12; i++) {
            final int index = i;
            String invDeal = String.format("INV-2026-%06d", i);
            if (investmentRepository.findByDealReference(invDeal).isEmpty()) {
                investmentRepository.save(new TreasuryInvestment(invDeal, "Term Money Market Deposit", new BigDecimal(500000 + index * 100000), Currency.USD, new BigDecimal("4.85"), Instant.now(), Instant.now().plus(90, ChronoUnit.DAYS), new BigDecimal("20500.00"), new BigDecimal(520500 + index * 100000)));
            }
        }

        // 14. 10+ Letters of Credit (Trade Finance)
        for (int i = 1; i <= 10; i++) {
            final int index = i;
            String lcNum = String.format("LC-2026-%06d", i);
            if (letterOfCreditRepository.findByLcNumber(lcNum).isEmpty()) {
                letterOfCreditRepository.save(new LetterOfCredit(lcNum, "Irrevocable Transferable Import LC", "Aurora Vietnam Ltd", vendorNames.get(index), new BigDecimal(250000 + index * 50000), Currency.USD, LetterOfCredit.LcStatus.ISSUED, Instant.now(), Instant.now().plus(180, ChronoUnit.DAYS), "Standard Chartered Singapore"));
            }
        }

        log.info("Comprehensive database seeding completed successfully! (16 Users, 11 Roles, 32 Perms, 16 Accounts, 1,050 Transactions, 42 Beneficiaries, 105 Payments, 105 Notifications, 52 Collections/Invoices, 12 FX Deals, 12 Investments, 10 LCs)");
    }
}
