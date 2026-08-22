package com.aurora.bank.tradefinance;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "letters_of_credit")
public class LetterOfCredit {

    public enum LcStatus {
        DRAFT, SUBMITTED, UNDER_REVIEW, APPROVED, ISSUED, AMENDED, DOCUMENTS_PRESENTED, COMPLETED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String lcNumber; // LC-2026-000054

    private String lcType; // Import LC, Export LC

    @Column(nullable = false)
    private String applicantName;

    @Column(nullable = false)
    private String beneficiaryName;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LcStatus status = LcStatus.ISSUED;

    private Instant issueDate;
    private Instant expiryDate;
    private String advisingBank;

    public LetterOfCredit() {}

    public LetterOfCredit(String lcNumber, String lcType, String applicantName, String beneficiaryName, BigDecimal amount, Currency currency, LcStatus status, Instant issueDate, Instant expiryDate, String advisingBank) {
        this.lcNumber = lcNumber;
        this.lcType = lcType;
        this.applicantName = applicantName;
        this.beneficiaryName = beneficiaryName;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
        this.advisingBank = advisingBank;
    }

    public Long getId() { return id; }
    public String getLcNumber() { return lcNumber; }
    public String getLcType() { return lcType; }
    public String getApplicantName() { return applicantName; }
    public String getBeneficiaryName() { return beneficiaryName; }
    public BigDecimal getAmount() { return amount; }
    public Currency getCurrency() { return currency; }
    public LcStatus getStatus() { return status; }
    public Instant getIssueDate() { return issueDate; }
    public Instant getExpiryDate() { return expiryDate; }
    public String getAdvisingBank() { return advisingBank; }
}
