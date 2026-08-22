package com.aurora.bank.integration;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/webhooks")
public class WebhookController {

    private final WebhookRepository webhookRepository;

    public WebhookController(WebhookRepository webhookRepository) {
        this.webhookRepository = webhookRepository;
    }

    @GetMapping
    public ApiResponse<List<Webhook>> getWebhooks() {
        return ApiResponse.ok(webhookRepository.findAll());
    }

    @PostMapping
    public ApiResponse<Webhook> createWebhook(@RequestBody Webhook webhook) {
        return ApiResponse.ok("Webhook configured successfully", webhookRepository.save(webhook));
    }
}
