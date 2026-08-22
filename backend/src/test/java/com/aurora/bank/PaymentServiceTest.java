package com.aurora.bank;

import com.aurora.bank.payment.Payment;
import com.aurora.bank.payment.PaymentRepository;
import com.aurora.bank.payment.PaymentService;
import com.aurora.bank.shared.Currency;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
public class PaymentServiceTest {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private PaymentRepository paymentRepository;

    @Test
    @DisplayName("Verify Payment Creation & Persistence")
    void testPaymentCreation() {
        Payment payment = new Payment();
        payment.setPaymentReference("PAY-TEST-999001");
        payment.setPaymentType(Payment.PaymentType.DOMESTIC);
        payment.setSourceAccountNumber("VN00100188");
        payment.setBeneficiaryName("Siemens Industrial AG");
        payment.setBeneficiaryAccountNumber("BEN-ACC-1001");
        payment.setAmount(new BigDecimal("15000000.00"));
        payment.setCurrency(Currency.VND);
        payment.setMakerUserId(3L);
        payment.setStatus(Payment.PaymentStatus.COMPLETED);
        payment.setPaymentPurpose("Commercial Vendor Test Invoice");

        Payment saved = paymentRepository.save(payment);
        assertNotNull(saved.getId());

        Optional<Payment> fetched = paymentRepository.findByPaymentReference("PAY-TEST-999001");
        assertTrue(fetched.isPresent());
        assertEquals(new BigDecimal("15000000.00"), fetched.get().getAmount());
    }
}
