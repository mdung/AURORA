package com.aurora.bank.investment;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "treasury_investments")
public class TreasuryInvestment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String dealReference; // INV-2026-0032

    private String productName; // Term Deposit, Money Market Deposit, Corporate Bond

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal principalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    private BigDecimal interestRatePercent;
    private Instant startDate;
    private Instant maturityDate;

    @Column(precision = 19, scale = 2)
    private BigDecimal accruedInterest;

    @Column(precision = 19, scale = 2)
    private BigDecimal estimatedProceeds;

    public TreasuryInvestment() {}

    public TreasuryInvestment(String dealReference, String productName, BigDecimal principalAmount, Currency currency, BigDecimal interestRatePercent, Instant startDate, Instant maturityDate, BigDecimal accruedInterest, BigDecimal estimatedProceeds) {
        this.dealReference = dealReference;
        this.productName = productName;
        this.principalAmount = principalAmount;
        this.currency = currency;
        this.interestRatePercent = interestRatePercent;
        this.startDate = startDate;
        this.maturityDate = maturityDate;
        this.accruedInterest = accruedInterest;
        this.estimatedProceeds = estimatedProceeds;
    }

    public Long getId() { return id; }
    public String getDealReference() { return dealReference; }
    public String getProductName() { return productName; }
    public BigDecimal getPrincipalAmount() { return principalAmount; }
    public Currency getCurrency() { return currency; }
    public BigDecimal getInterestRatePercent() { return interestRatePercent; }
    public Instant getStartDate() { return startDate; }
    public Instant getMaturityDate() { return maturityDate; }
    public BigDecimal getAccruedInterest() { return accruedInterest; }
    public BigDecimal getEstimatedProceeds() { return estimatedProceeds; }
}
