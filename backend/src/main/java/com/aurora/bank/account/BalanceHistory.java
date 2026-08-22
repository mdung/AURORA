package com.aurora.bank.account;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "balance_histories")
public class BalanceHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long accountId;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal ledgerBalance;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal availableBalance;

    private Instant snapshotDate;

    public BalanceHistory() {
        this.snapshotDate = Instant.now();
    }

    public BalanceHistory(Long accountId, BigDecimal ledgerBalance, BigDecimal availableBalance) {
        this.accountId = accountId;
        this.ledgerBalance = ledgerBalance;
        this.availableBalance = availableBalance;
        this.snapshotDate = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
    public BigDecimal getLedgerBalance() { return ledgerBalance; }
    public void setLedgerBalance(BigDecimal ledgerBalance) { this.ledgerBalance = ledgerBalance; }
    public BigDecimal getAvailableBalance() { return availableBalance; }
    public void setAvailableBalance(BigDecimal availableBalance) { this.availableBalance = availableBalance; }
    public Instant getSnapshotDate() { return snapshotDate; }
    public void setSnapshotDate(Instant snapshotDate) { this.snapshotDate = snapshotDate; }
}
