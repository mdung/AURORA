package com.aurora.bank.fx;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "fx_deals")
public class FxDeal {

    public enum DealType { SPOT, FORWARD, SWAP }
    public enum DealStatus { BOOKED, SETTLED, CANCELLED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String dealReference; // FX-2026-000021

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DealType dealType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency buyCurrency;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal buyAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency sellCurrency;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal sellAmount;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal rate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DealStatus status = DealStatus.BOOKED;

    private Instant settlementDate;
    private Instant bookedAt;

    public FxDeal() {
        this.bookedAt = Instant.now();
    }

    public FxDeal(String dealReference, DealType dealType, Currency buyCurrency, BigDecimal buyAmount, Currency sellCurrency, BigDecimal sellAmount, BigDecimal rate, Instant settlementDate) {
        this.dealReference = dealReference;
        this.dealType = dealType;
        this.buyCurrency = buyCurrency;
        this.buyAmount = buyAmount;
        this.sellCurrency = sellCurrency;
        this.sellAmount = sellAmount;
        this.rate = rate;
        this.settlementDate = settlementDate;
        this.status = DealStatus.BOOKED;
        this.bookedAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getDealReference() { return dealReference; }
    public void setDealReference(String dealReference) { this.dealReference = dealReference; }
    public DealType getDealType() { return dealType; }
    public Currency getBuyCurrency() { return buyCurrency; }
    public BigDecimal getBuyAmount() { return buyAmount; }
    public Currency getSellCurrency() { return sellCurrency; }
    public BigDecimal getSellAmount() { return sellAmount; }
    public BigDecimal getRate() { return rate; }
    public DealStatus getStatus() { return status; }
    public Instant getSettlementDate() { return settlementDate; }
    public void setSettlementDate(Instant settlementDate) { this.settlementDate = settlementDate; }
    public Instant getBookedAt() { return bookedAt; }
}
