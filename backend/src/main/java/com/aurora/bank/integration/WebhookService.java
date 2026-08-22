package com.aurora.bank.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;
import java.util.List;

@Service
public class WebhookService {

    private static final Logger log = LoggerFactory.getLogger(WebhookService.class);
    private final WebhookRepository webhookRepository;

    public WebhookService(WebhookRepository webhookRepository) {
        this.webhookRepository = webhookRepository;
    }

    public String computeHmacSha256(String payload, String secret) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKey = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(secretKey);
            byte[] hmacBytes = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hmacBytes);
        } catch (Exception e) {
            return "";
        }
    }

    public void dispatchEvent(String eventType, String payload) {
        List<Webhook> webhooks = webhookRepository.findAll();
        for (Webhook wh : webhooks) {
            if (wh.isEnabled() && wh.getEvents().contains(eventType)) {
                String signature = computeHmacSha256(payload, wh.getSecret());
                log.info("DISPATCHING WEBHOOK to {} [Event: {}, Signature: X-Aurora-Signature={}]", wh.getTargetUrl(), eventType, signature);
            }
        }
    }
}
