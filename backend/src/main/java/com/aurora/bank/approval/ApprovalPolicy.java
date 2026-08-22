package com.aurora.bank.approval;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "approval_policies")
public class ApprovalPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    @Column(precision = 19, scale = 2)
    private BigDecimal minAmount;

    @Column(precision = 19, scale = 2)
    private BigDecimal maxAmount;

    private int requiredApproversCount;

    @Column(nullable = false)
    private String requiredRole;

    private boolean active = true;

    public ApprovalPolicy() {}

    public ApprovalPolicy(String name, Currency currency, BigDecimal minAmount, BigDecimal maxAmount, int requiredApproversCount, String requiredRole) {
        this.name = name;
        this.currency = currency;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.requiredApproversCount = requiredApproversCount;
        this.requiredRole = requiredRole;
        this.active = true;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Currency getCurrency() { return currency; }
    public void setCurrency(Currency currency) { this.currency = currency; }
    public BigDecimal getMinAmount() { return minAmount; }
    public void setMinAmount(BigDecimal minAmount) { this.minAmount = minAmount; }
    public BigDecimal getMaxAmount() { return maxAmount; }
    public void setMaxAmount(BigDecimal maxAmount) { this.maxAmount = maxAmount; }
    public int getRequiredApproversCount() { return requiredApproversCount; }
    public void setRequiredApproversCount(int requiredApproversCount) { this.requiredApproversCount = requiredApproversCount; }
    public String getRequiredRole() { return requiredRole; }
    public void setRequiredRole(String requiredRole) { this.requiredRole = requiredRole; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
