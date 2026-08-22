package com.aurora.bank.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class BrevoEmailService {

    private static final Logger log = LoggerFactory.getLogger(BrevoEmailService.class);

    private final String apiKey;
    private final String senderEmail;
    private final String senderName;
    private final String appBaseUrl;
    private final RestTemplate restTemplate;

    public BrevoEmailService(
            @Value("${aurora.brevo.api-key:}") String apiKey,
            @Value("${aurora.brevo.sender-email:noreply@aurora-demo.com}") String senderEmail,
            @Value("${aurora.brevo.sender-name:AURORA Corporate Banking}") String senderName,
            @Value("${aurora.app-base-url:http://localhost:5173}") String appBaseUrl
    ) {
        this.apiKey = apiKey;
        this.senderEmail = senderEmail;
        this.senderName = senderName;
        this.appBaseUrl = appBaseUrl;
        this.restTemplate = new RestTemplate();
    }

    public boolean isBrevoConfigured() {
        return StringUtils.hasText(apiKey);
    }

    public void sendEmail(String toEmail, String toName, String subject, String htmlContent) {
        if (!isBrevoConfigured()) {
            log.info("========== DEV EMAIL ADAPTER (BREVO MOCK) ==========");
            log.info("TO: {} <{}>", toName, toEmail);
            log.info("SUBJECT: {}", subject);
            log.info("CONTENT SAMPLE: {}", htmlContent.length() > 200 ? htmlContent.substring(0, 200) + "..." : htmlContent);
            log.info("====================================================");
            return;
        }

        try {
            String url = "https://api.brevo.com/v3/smtp/email";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("api-key", apiKey);

            Map<String, Object> body = Map.of(
                    "sender", Map.of("email", senderEmail, "name", senderName),
                    "to", List.of(Map.of("email", toEmail, "name", toName)),
                    "subject", subject,
                    "htmlContent", htmlContent
            );

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
            ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
            log.info("Dispatched Brevo email to {}, status: {}", toEmail, response.getStatusCode());
        } catch (Exception e) {
            log.error("Failed to send Brevo email to {}", toEmail, e);
        }
    }

    public void sendPasswordResetEmail(String email, String fullName, String token) {
        String resetUrl = appBaseUrl + "/reset-password?token=" + token;
        String html = """
                <div style="font-family: Arial, sans-serif; padding: 20px; background-color: #0b0f19; color: #ffffff;">
                    <h2 style="color: #3b82f6;">AURORA Corporate Banking</h2>
                    <p>Dear %s,</p>
                    <p>You requested a password reset for your corporate banking account.</p>
                    <p><a href="%s" style="background-color: #2563eb; color: white; padding: 10px 20px; text-decoration: none; border-radius: 6px;">Reset Password</a></p>
                    <p>If you did not request this, please contact treasury security immediately.</p>
                </div>
                """.formatted(fullName, resetUrl);
        sendEmail(email, fullName, "AURORA — Security: Password Reset Request", html);
    }

    public void sendPaymentSubmittedEmail(String email, String fullName, String paymentRef, String amountStr) {
        String html = """
                <div style="font-family: Arial, sans-serif; padding: 20px; background-color: #0b0f19; color: #ffffff;">
                    <h2 style="color: #3b82f6;">AURORA Payment Hub</h2>
                    <p>Dear %s,</p>
                    <p>Payment <strong>%s</strong> for <strong>%s</strong> has been submitted and is pending approval.</p>
                </div>
                """.formatted(fullName, paymentRef, amountStr);
        sendEmail(email, fullName, "AURORA — Payment Submitted: " + paymentRef, html);
    }

    public void sendPaymentApprovedEmail(String email, String fullName, String paymentRef, String amountStr) {
        String html = """
                <div style="font-family: Arial, sans-serif; padding: 20px; background-color: #0b0f19; color: #ffffff;">
                    <h2 style="color: #10b981;">AURORA Payment Approved</h2>
                    <p>Dear %s,</p>
                    <p>Payment <strong>%s</strong> for <strong>%s</strong> has been approved and executed.</p>
                </div>
                """.formatted(fullName, paymentRef, amountStr);
        sendEmail(email, fullName, "AURORA — Payment Approved: " + paymentRef, html);
    }
}
