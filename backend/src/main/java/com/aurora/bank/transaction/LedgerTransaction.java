package com.aurora.bank.transaction;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ledger_transactions")
public class LedgerTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String transactionRef; // e.g. TXN-2026-000889

    private String paymentRef;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal totalAmount;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "transaction")
    private List<LedgerEntry> entries = new ArrayList<>();

    private Instant timestamp;

    public LedgerTransaction() {
        this.timestamp = Instant.now();
    }

    public LedgerTransaction(String transactionRef, String paymentRef, String description, Currency currency, BigDecimal totalAmount) {
        this.transactionRef = transactionRef;
        this.paymentRef = paymentRef;
        this.description = description;
        this.currency = currency;
        this.totalAmount = totalAmount;
        this.timestamp = Instant.now();
    }

    public void addEntry(LedgerEntry entry) {
        entry.setTransaction(this);
        this.entries.add(entry);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTransactionRef() { return transactionRef; }
    public void setTransactionRef(String transactionRef) { this.transactionRef = transactionRef; }
    public String getPaymentRef() { return paymentRef; }
    public void setPaymentRef(String paymentRef) { this.paymentRef = paymentRef; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Currency getCurrency() { return currency; }
    public void setCurrency(Currency currency) { this.currency = currency; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public List<LedgerEntry> getEntries() { return entries; }
    public void setEntries(List<LedgerEntry> entries) { this.entries = entries; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
