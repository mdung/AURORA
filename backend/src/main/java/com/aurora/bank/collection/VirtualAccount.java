package com.aurora.bank.collection;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "virtual_accounts")
public class VirtualAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String virtualAccountNumber; // e.g. VA-00010001

    @Column(nullable = false)
    private String masterAccountNumber;

    @Column(nullable = false)
    private String customerName;

    private String customerCode;
    private boolean active = true;
    private Instant createdAt;

    public VirtualAccount() {
        this.createdAt = Instant.now();
    }

    public VirtualAccount(String virtualAccountNumber, String masterAccountNumber, String customerName, String customerCode) {
        this.virtualAccountNumber = virtualAccountNumber;
        this.masterAccountNumber = masterAccountNumber;
        this.customerName = customerName;
        this.customerCode = customerCode;
        this.active = true;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getVirtualAccountNumber() { return virtualAccountNumber; }
    public String getMasterAccountNumber() { return masterAccountNumber; }
    public String getCustomerName() { return customerName; }
    public String getCustomerCode() { return customerCode; }
    public boolean isActive() { return active; }
    public Instant getCreatedAt() { return createdAt; }
}
