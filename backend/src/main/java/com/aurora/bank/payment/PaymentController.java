package com.aurora.bank.payment;

import com.aurora.bank.identity.User;
import com.aurora.bank.shared.ApiResponse;
import com.aurora.bank.shared.OrganizationContextFilter;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;
    private final PaymentService paymentService;

    public PaymentController(PaymentRepository paymentRepository, PaymentService paymentService) {
        this.paymentRepository = paymentRepository;
        this.paymentService = paymentService;
    }

    @GetMapping
    public ApiResponse<List<Payment>> getPayments(@RequestParam(required = false) Long legalEntityId) {
        Long targetEntityId = legalEntityId != null ? legalEntityId : OrganizationContextFilter.getCurrentLegalEntityId();
        if (targetEntityId != null) {
            return ApiResponse.ok(paymentRepository.findByLegalEntityIdOrderByCreatedAtDesc(targetEntityId));
        }
        return ApiResponse.ok(paymentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Payment> getPaymentById(@PathVariable Long id) {
        return ApiResponse.ok(paymentRepository.findById(id).orElseThrow());
    }

    @PostMapping
    public ApiResponse<Payment> createPayment(
            @RequestBody Payment payment,
            @AuthenticationPrincipal User user
    ) {
        Payment created = paymentService.createPayment(payment, user);
        return ApiResponse.ok("Payment created successfully", created);
    }
}
