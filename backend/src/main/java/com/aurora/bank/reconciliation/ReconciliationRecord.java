package com.aurora.bank.reconciliation;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "reconciliation_records")
public class ReconciliationRecord {

    public enum MatchStatus {
        MATCHED, PARTIAL_MATCH, UNMATCHED, MANUAL_REVIEW
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionRef;
    private String invoiceNumber;
    private String virtualAccountNumber;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MatchStatus matchStatus = MatchStatus.MATCHED;

    private double confidenceScore;
    private String notes;
    private Instant matchedAt;

    public ReconciliationRecord() {
        this.matchedAt = Instant.now();
    }

    public ReconciliationRecord(String transactionRef, String invoiceNumber, String virtualAccountNumber, BigDecimal amount, Currency currency, MatchStatus matchStatus, double confidenceScore, String notes) {
        this.transactionRef = transactionRef;
        this.invoiceNumber = invoiceNumber;
        this.virtualAccountNumber = virtualAccountNumber;
        this.amount = amount;
        this.currency = currency;
        this.matchStatus = matchStatus;
        this.confidenceScore = confidenceScore;
        this.notes = notes;
        this.matchedAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getTransactionRef() { return transactionRef; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public String getVirtualAccountNumber() { return virtualAccountNumber; }
    public BigDecimal getAmount() { return amount; }
    public Currency getCurrency() { return currency; }
    public MatchStatus getMatchStatus() { return matchStatus; }
    public double getConfidenceScore() { return confidenceScore; }
    public String getNotes() { return notes; }
    public Instant getMatchedAt() { return matchedAt; }
}
