package com.aurora.bank.entitlement;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "approval_limits")
public class ApprovalLimit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String roleName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    @Column(precision = 19, scale = 2)
    private BigDecimal singleTransactionLimit;

    @Column(precision = 19, scale = 2)
    private BigDecimal dailyLimit;

    public ApprovalLimit() {}

    public ApprovalLimit(String roleName, Currency currency, BigDecimal singleTransactionLimit, BigDecimal dailyLimit) {
        this.roleName = roleName;
        this.currency = currency;
        this.singleTransactionLimit = singleTransactionLimit;
        this.dailyLimit = dailyLimit;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
    public Currency getCurrency() { return currency; }
    public void setCurrency(Currency currency) { this.currency = currency; }
    public BigDecimal getSingleTransactionLimit() { return singleTransactionLimit; }
    public void setSingleTransactionLimit(BigDecimal singleTransactionLimit) { this.singleTransactionLimit = singleTransactionLimit; }
    public BigDecimal getDailyLimit() { return dailyLimit; }
    public void setDailyLimit(BigDecimal dailyLimit) { this.dailyLimit = dailyLimit; }
}
