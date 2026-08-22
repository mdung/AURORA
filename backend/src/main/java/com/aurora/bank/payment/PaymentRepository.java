package com.aurora.bank.payment;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByPaymentReference(String paymentReference);
    List<Payment> findByLegalEntityIdOrderByCreatedAtDesc(Long legalEntityId);
    List<Payment> findByStatusOrderByCreatedAtDesc(Payment.PaymentStatus status);
}
