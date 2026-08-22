package com.aurora.bank.shared;

import java.time.Instant;
import java.util.Map;

public class ErrorResponse {
    private String code;
    private String message;
    private String correlationId;
    private Map<String, Object> details;
    private Instant timestamp;

    public ErrorResponse(String code, String message, String correlationId, Map<String, Object> details) {
        this.code = code;
        this.message = message;
        this.correlationId = correlationId;
        this.details = details;
        this.timestamp = Instant.now();
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
    public String getCorrelationId() { return correlationId; }
    public Map<String, Object> getDetails() { return details; }
    public Instant getTimestamp() { return timestamp; }
}
