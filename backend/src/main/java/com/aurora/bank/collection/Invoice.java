package com.aurora.bank.collection;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "invoices")
public class Invoice {

    public enum Status {
        UNPAID, PARTIALLY_PAID, PAID, CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String invoiceNumber; // e.g. INV-2026-001922

    @Column(nullable = false)
    private String customerName;

    private String virtualAccountNumber;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal totalAmount;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal paidAmount = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.UNPAID;

    private Instant dueDate;
    private Instant createdAt;

    public Invoice() {
        this.createdAt = Instant.now();
    }

    public Invoice(String invoiceNumber, String customerName, String virtualAccountNumber, BigDecimal totalAmount, Currency currency, Instant dueDate) {
        this.invoiceNumber = invoiceNumber;
        this.customerName = customerName;
        this.virtualAccountNumber = virtualAccountNumber;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.dueDate = dueDate;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public String getCustomerName() { return customerName; }
    public String getVirtualAccountNumber() { return virtualAccountNumber; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public BigDecimal getPaidAmount() { return paidAmount; }
    public void setPaidAmount(BigDecimal paidAmount) { this.paidAmount = paidAmount; }
    public Currency getCurrency() { return currency; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Instant getDueDate() { return dueDate; }
    public Instant getCreatedAt() { return createdAt; }
}
