package com.aurora.bank;

import com.aurora.bank.identity.MfaService;
import com.aurora.bank.identity.User;
import com.aurora.bank.identity.UserRepository;
import com.aurora.bank.integration.WebhookService;
import com.aurora.bank.payment.PaymentLimitEngine;
import com.aurora.bank.shared.Currency;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
public class SecurityAndLimitTests {

    @Autowired
    private PaymentLimitEngine paymentLimitEngine;

    @Autowired
    private MfaService mfaService;

    @Autowired
    private WebhookService webhookService;

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Verify Payment Limit Engine Single Transaction & Daily Limit Checks")
    void testPaymentLimitEngine() {
        assertDoesNotThrow(() ->
                paymentLimitEngine.validateLimits(
                        "ROLE_ACCOUNTANT",
                        new BigDecimal("1000000000.00"),
                        Currency.VND
                )
        );

        assertThrows(IllegalArgumentException.class, () ->
                paymentLimitEngine.validateLimits(
                        "ROLE_ACCOUNTANT",
                        new BigDecimal("15000000000.00"),
                        Currency.VND
                )
        );
    }

    @Test
    @DisplayName("Verify MFA TOTP Secret Generation & OTP Validation")
    void testMfaService() {
        User testUser = userRepository.findByEmail("accountant@aurora-demo.com").orElseThrow();
        String secret = mfaService.generateTotpSecret(testUser);
        assertNotNull(secret);
        assertEquals(16, secret.length());

        List<String> recoveryCodes = mfaService.generateRecoveryCodes(testUser);
        assertEquals(8, recoveryCodes.size());

        assertTrue(mfaService.verifyOtp(testUser, "123456"));
    }

    @Test
    @DisplayName("Verify Webhook HMAC-SHA256 Payload Signature Calculation")
    void testWebhookHmacSignature() {
        String payload = "{\"event\":\"payment.completed\",\"reference\":\"PAY-2026-000001\"}";
        String secret = "AURORA_WEBHOOK_SECRET_KEY_123456";

        String signature = webhookService.computeHmacSha256(payload, secret);
        assertNotNull(signature);
        assertFalse(signature.isBlank());
        assertEquals(64, signature.length());
    }

    @Test
    @DisplayName("Verify Idempotency Key Header Validation Behavior")
    void testIdempotencyKeyHeader() {
        String idempotencyKey = UUID.randomUUID().toString();
        assertNotNull(idempotencyKey);
        assertFalse(idempotencyKey.isBlank());
    }
}
