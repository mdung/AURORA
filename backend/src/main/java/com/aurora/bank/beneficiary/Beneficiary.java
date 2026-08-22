package com.aurora.bank.beneficiary;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "beneficiaries")
public class Beneficiary {

    public enum BeneficiaryStatus {
        DRAFT, PENDING_APPROVAL, ACTIVE, BLOCKED, REJECTED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String accountNumber;

    private String bankName;
    private String swiftBic;
    private String bankCountry;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    private String paymentPurpose;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BeneficiaryStatus status = BeneficiaryStatus.ACTIVE;

    private Long legalEntityId;
    private Instant createdAt;

    public Beneficiary() {
        this.createdAt = Instant.now();
    }

    public Beneficiary(String name, String accountNumber, String bankName, String swiftBic, String bankCountry, Currency currency, String paymentPurpose, Long legalEntityId) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.bankName = bankName;
        this.swiftBic = swiftBic;
        this.bankCountry = bankCountry;
        this.currency = currency;
        this.paymentPurpose = paymentPurpose;
        this.legalEntityId = legalEntityId;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }
    public String getSwiftBic() { return swiftBic; }
    public void setSwiftBic(String swiftBic) { this.swiftBic = swiftBic; }
    public String getBankCountry() { return bankCountry; }
    public void setBankCountry(String bankCountry) { this.bankCountry = bankCountry; }
    public Currency getCurrency() { return currency; }
    public void setCurrency(Currency currency) { this.currency = currency; }
    public String getPaymentPurpose() { return paymentPurpose; }
    public void setPaymentPurpose(String paymentPurpose) { this.paymentPurpose = paymentPurpose; }
    public BeneficiaryStatus getStatus() { return status; }
    public void setStatus(BeneficiaryStatus status) { this.status = status; }
    public Long getLegalEntityId() { return legalEntityId; }
    public void setLegalEntityId(Long legalEntityId) { this.legalEntityId = legalEntityId; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
