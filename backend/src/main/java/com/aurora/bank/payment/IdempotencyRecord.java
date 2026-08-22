package com.aurora.bank.payment;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "idempotency_records")
public class IdempotencyRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String idempotencyKey;

    @Column(columnDefinition = "TEXT")
    private String responsePayload;

    private int statusCode;
    private Instant createdAt;

    public IdempotencyRecord() {
        this.createdAt = Instant.now();
    }

    public IdempotencyRecord(String idempotencyKey, String responsePayload, int statusCode) {
        this.idempotencyKey = idempotencyKey;
        this.responsePayload = responsePayload;
        this.statusCode = statusCode;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getIdempotencyKey() { return idempotencyKey; }
    public String getResponsePayload() { return responsePayload; }
    public int getStatusCode() { return statusCode; }
    public Instant getCreatedAt() { return createdAt; }
}
