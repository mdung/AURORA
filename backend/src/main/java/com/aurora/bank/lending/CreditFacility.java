package com.aurora.bank.lending;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "credit_facilities")
public class CreditFacility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String facilityNumber; // e.g. CF-2026-001

    private String facilityType; // Revolving Credit, Working Capital, Term Loan

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal totalLimit;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal usedLimit;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal availableLimit;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    private BigDecimal interestRate; // e.g. 5.5%
    private Instant expiryDate;

    public CreditFacility() {}

    public CreditFacility(String facilityNumber, String facilityType, BigDecimal totalLimit, BigDecimal usedLimit, Currency currency, BigDecimal interestRate, Instant expiryDate) {
        this.facilityNumber = facilityNumber;
        this.facilityType = facilityType;
        this.totalLimit = totalLimit;
        this.usedLimit = usedLimit;
        this.availableLimit = totalLimit.subtract(usedLimit);
        this.currency = currency;
        this.interestRate = interestRate;
        this.expiryDate = expiryDate;
    }

    public Long getId() { return id; }
    public String getFacilityNumber() { return facilityNumber; }
    public String getFacilityType() { return facilityType; }
    public BigDecimal getTotalLimit() { return totalLimit; }
    public BigDecimal getUsedLimit() { return usedLimit; }
    public BigDecimal getAvailableLimit() { return availableLimit; }
    public Currency getCurrency() { return currency; }
    public BigDecimal getInterestRate() { return interestRate; }
    public Instant getExpiryDate() { return expiryDate; }
}
