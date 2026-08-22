package com.aurora.bank.transaction;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ledger_entries")
public class LedgerEntry {

    public enum EntryType {
        DEBIT, CREDIT
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id")
    private LedgerTransaction transaction;

    @Column(nullable = false)
    private String accountNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntryType type;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    private String counterpartyName;
    private String counterpartyAccount;

    public LedgerEntry() {}

    public LedgerEntry(String accountNumber, EntryType type, BigDecimal amount, String counterpartyName, String counterpartyAccount) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.counterpartyName = counterpartyName;
        this.counterpartyAccount = counterpartyAccount;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LedgerTransaction getTransaction() { return transaction; }
    public void setTransaction(LedgerTransaction transaction) { this.transaction = transaction; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public EntryType getType() { return type; }
    public void setType(EntryType type) { this.type = type; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCounterpartyName() { return counterpartyName; }
    public void setCounterpartyName(String counterpartyName) { this.counterpartyName = counterpartyName; }
    public String getCounterpartyAccount() { return counterpartyAccount; }
    public void setCounterpartyAccount(String counterpartyAccount) { this.counterpartyAccount = counterpartyAccount; }
}
