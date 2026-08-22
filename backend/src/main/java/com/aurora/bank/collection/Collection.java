package com.aurora.bank.collection;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "collections")
public class Collection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String collectionRef;

    @Column(nullable = false)
    private String virtualAccountNumber;

    @Column(nullable = false)
    private String payerName;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    private String paymentReference;
    private String matchedInvoiceNumber;
    private Instant receivedAt;

    public Collection() {
        this.receivedAt = Instant.now();
    }

    public Collection(String collectionRef, String virtualAccountNumber, String payerName, BigDecimal amount, Currency currency, String paymentReference, String matchedInvoiceNumber) {
        this.collectionRef = collectionRef;
        this.virtualAccountNumber = virtualAccountNumber;
        this.payerName = payerName;
        this.amount = amount;
        this.currency = currency;
        this.paymentReference = paymentReference;
        this.matchedInvoiceNumber = matchedInvoiceNumber;
        this.receivedAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getCollectionRef() { return collectionRef; }
    public String getVirtualAccountNumber() { return virtualAccountNumber; }
    public String getPayerName() { return payerName; }
    public BigDecimal getAmount() { return amount; }
    public Currency getCurrency() { return currency; }
    public String getPaymentReference() { return paymentReference; }
    public String getMatchedInvoiceNumber() { return matchedInvoiceNumber; }
    public Instant getReceivedAt() { return receivedAt; }
}
