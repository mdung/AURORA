package com.aurora.bank.integration;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "webhooks")
public class Webhook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String targetUrl;

    @Column(nullable = false)
    private String secret;

    @Column(nullable = false)
    private String events; // comma-separated e.g. payment.created,payment.completed

    private boolean enabled = true;
    private Instant createdAt;

    public Webhook() {
        this.createdAt = Instant.now();
    }

    public Webhook(String targetUrl, String secret, String events) {
        this.targetUrl = targetUrl;
        this.secret = secret;
        this.events = events;
        this.enabled = true;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getTargetUrl() { return targetUrl; }
    public String getSecret() { return secret; }
    public String getEvents() { return events; }
    public boolean isEnabled() { return enabled; }
    public Instant getCreatedAt() { return createdAt; }
}
