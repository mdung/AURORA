package com.aurora.bank;

import com.aurora.bank.approval.ApprovalRepository;
import com.aurora.bank.approval.ApprovalRequest;
import com.aurora.bank.approval.ApprovalService;
import com.aurora.bank.identity.User;
import com.aurora.bank.identity.UserRepository;
import com.aurora.bank.payment.Payment;
import com.aurora.bank.payment.PaymentRepository;
import com.aurora.bank.payment.PaymentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
@ActiveProfiles("demo")
class AuroraBackendApplicationTests {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private ApprovalService approvalService;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ApprovalRepository approvalRepository;

    @Test
    void contextLoads() {
        Assertions.assertTrue(userRepository.count() > 0, "Users should be seeded");
    }

    @Test
    void testPaymentAndApprovalFlow() {
        User maker = userRepository.findByUsername("accountant").orElseThrow();
        User approver = userRepository.findByUsername("approver").orElseThrow();

        Payment newPayment = new Payment();
        newPayment.setPaymentType(Payment.PaymentType.DOMESTIC);
        newPayment.setSourceAccountNumber("VN00100188");
        newPayment.setBeneficiaryName("Saigon Logistics Joint Stock Co");
        newPayment.setBeneficiaryAccountNumber("VN998877665544");
        newPayment.setAmount(new BigDecimal("500000000.00")); // 500M VND -> Requires approval
        newPayment.setPaymentPurpose("Unit Test Freight Payment");

        Payment created = paymentService.createPayment(newPayment, maker);
        Assertions.assertEquals(Payment.PaymentStatus.PENDING_APPROVAL, created.getStatus());

        List<ApprovalRequest> pending = approvalService.getPendingApprovals();
        Assertions.assertFalse(pending.isEmpty());

        ApprovalRequest targetApproval = pending.stream()
                .filter(a -> a.getTargetResourceId().equals(created.getId()))
                .findFirst().orElseThrow();

        // Test Segregation of Duties: Maker attempting to approve own transaction should fail
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            approvalService.approveRequest(targetApproval.getId(), maker, "Self-approval attempt");
        }, "Maker must be forbidden from approving their own transaction");

        // Approver approves request
        ApprovalRequest approved = approvalService.approveRequest(targetApproval.getId(), approver, "Approved by FD");
        Assertions.assertEquals(ApprovalRequest.Status.APPROVED, approved.getStatus());

        Payment executedPayment = paymentRepository.findById(created.getId()).orElseThrow();
        Assertions.assertEquals(Payment.PaymentStatus.COMPLETED, executedPayment.getStatus());
    }
}
