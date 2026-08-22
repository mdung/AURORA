package com.aurora.bank.fx;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "fx_rates")
public class FxRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String currencyPair; // e.g. USD/VND, EUR/USD, GBP/USD

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency baseCurrency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency targetCurrency;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal bidRate;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal askRate;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal midRate;

    private String change24h;
    private boolean simulated = true;
    private Instant updatedAt;

    public FxRate() {
        this.updatedAt = Instant.now();
    }

    public FxRate(String currencyPair, Currency baseCurrency, Currency targetCurrency, BigDecimal bidRate, BigDecimal askRate, BigDecimal midRate, String change24h) {
        this.currencyPair = currencyPair;
        this.baseCurrency = baseCurrency;
        this.targetCurrency = targetCurrency;
        this.bidRate = bidRate;
        this.askRate = askRate;
        this.midRate = midRate;
        this.change24h = change24h;
        this.simulated = true;
        this.updatedAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getCurrencyPair() { return currencyPair; }
    public Currency getBaseCurrency() { return baseCurrency; }
    public Currency getTargetCurrency() { return targetCurrency; }
    public BigDecimal getBidRate() { return bidRate; }
    public BigDecimal getAskRate() { return askRate; }
    public BigDecimal getMidRate() { return midRate; }
    public String getChange24h() { return change24h; }
    public boolean isSimulated() { return simulated; }
    public Instant getUpdatedAt() { return updatedAt; }
}
