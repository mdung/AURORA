package com.aurora.bank.account;

import com.aurora.bank.organization.LegalEntity;
import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "bank_accounts")
public class BankAccount {

    public enum AccountType {
        CURRENT, SAVINGS, PAYROLL, COLLECTION, ESCROW, INVESTMENT, LOAN, VIRTUAL_MASTER
    }

    public enum AccountStatus {
        ACTIVE, BLOCKED, DORMANT, CLOSED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    private String iban;
    private String nickname;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType accountType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus status = AccountStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "legal_entity_id", nullable = false)
    private LegalEntity legalEntity;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal ledgerBalance;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal availableBalance;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal blockedBalance = BigDecimal.ZERO;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal overdraftLimit = BigDecimal.ZERO;

    private String branchName;
    private String bankBicSwift;
    private Instant createdAt;

    public BankAccount() {
        this.createdAt = Instant.now();
    }

    public BankAccount(String accountNumber, String iban, String nickname, Currency currency, AccountType accountType, LegalEntity legalEntity, BigDecimal ledgerBalance, BigDecimal availableBalance) {
        this.accountNumber = accountNumber;
        this.iban = iban;
        this.nickname = nickname;
        this.currency = currency;
        this.accountType = accountType;
        this.legalEntity = legalEntity;
        this.ledgerBalance = ledgerBalance;
        this.availableBalance = availableBalance;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getIban() { return iban; }
    public void setIban(String iban) { this.iban = iban; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public Currency getCurrency() { return currency; }
    public void setCurrency(Currency currency) { this.currency = currency; }
    public AccountType getAccountType() { return accountType; }
    public void setAccountType(AccountType accountType) { this.accountType = accountType; }
    public AccountStatus getStatus() { return status; }
    public void setStatus(AccountStatus status) { this.status = status; }
    public LegalEntity getLegalEntity() { return legalEntity; }
    public void setLegalEntity(LegalEntity legalEntity) { this.legalEntity = legalEntity; }
    public BigDecimal getLedgerBalance() { return ledgerBalance; }
    public void setLedgerBalance(BigDecimal ledgerBalance) { this.ledgerBalance = ledgerBalance; }
    public BigDecimal getAvailableBalance() { return availableBalance; }
    public void setAvailableBalance(BigDecimal availableBalance) { this.availableBalance = availableBalance; }
    public BigDecimal getBlockedBalance() { return blockedBalance; }
    public void setBlockedBalance(BigDecimal blockedBalance) { this.blockedBalance = blockedBalance; }
    public BigDecimal getOverdraftLimit() { return overdraftLimit; }
    public void setOverdraftLimit(BigDecimal overdraftLimit) { this.overdraftLimit = overdraftLimit; }
    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }
    public String getBankBicSwift() { return bankBicSwift; }
    public void setBankBicSwift(String bankBicSwift) { this.bankBicSwift = bankBicSwift; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
