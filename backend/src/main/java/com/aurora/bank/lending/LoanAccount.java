package com.aurora.bank.lending;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "loan_accounts")
public class LoanAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String loanNumber; // e.g. LN-2026-00091

    private String facilityNumber;
    private String loanType; // Working Capital, Equipment Loan

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal principalAmount;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal outstandingBalance;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    private BigDecimal interestRate;
    private Instant nextPaymentDueDate;
    private BigDecimal nextPaymentAmount;
    private Instant maturityDate;

    public LoanAccount() {}

    public LoanAccount(String loanNumber, String facilityNumber, String loanType, BigDecimal principalAmount, BigDecimal outstandingBalance, Currency currency, BigDecimal interestRate, Instant nextPaymentDueDate, BigDecimal nextPaymentAmount, Instant maturityDate) {
        this.loanNumber = loanNumber;
        this.facilityNumber = facilityNumber;
        this.loanType = loanType;
        this.principalAmount = principalAmount;
        this.outstandingBalance = outstandingBalance;
        this.currency = currency;
        this.interestRate = interestRate;
        this.nextPaymentDueDate = nextPaymentDueDate;
        this.nextPaymentAmount = nextPaymentAmount;
        this.maturityDate = maturityDate;
    }

    public Long getId() { return id; }
    public String getLoanNumber() { return loanNumber; }
    public String getFacilityNumber() { return facilityNumber; }
    public String getLoanType() { return loanType; }
    public BigDecimal getPrincipalAmount() { return principalAmount; }
    public BigDecimal getOutstandingBalance() { return outstandingBalance; }
    public Currency getCurrency() { return currency; }
    public BigDecimal getInterestRate() { return interestRate; }
    public Instant getNextPaymentDueDate() { return nextPaymentDueDate; }
    public BigDecimal getNextPaymentAmount() { return nextPaymentAmount; }
    public Instant getMaturityDate() { return maturityDate; }
}
