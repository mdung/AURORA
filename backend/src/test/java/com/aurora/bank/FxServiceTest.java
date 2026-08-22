package com.aurora.bank;

import com.aurora.bank.fx.FxDeal;
import com.aurora.bank.fx.FxDealRepository;
import com.aurora.bank.fx.FxRate;
import com.aurora.bank.fx.FxRateRepository;
import com.aurora.bank.shared.Currency;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
public class FxServiceTest {

    @Autowired
    private FxRateRepository fxRateRepository;

    @Autowired
    private FxDealRepository fxDealRepository;

    @Test
    @DisplayName("Verify FX Spot/Forward Deal Booking & Rate Queries")
    void testFxDealBooking() {
        List<FxRate> rates = fxRateRepository.findAll();
        assertFalse(rates.isEmpty());

        FxRate rate = rates.get(0);
        assertNotNull(rate.getAskRate());

        FxDeal deal = new FxDeal(
                "DEAL-FX-2026-00099",
                FxDeal.DealType.SPOT,
                Currency.USD,
                new BigDecimal("100000.00"),
                Currency.VND,
                new BigDecimal("2545000000.00"),
                rate.getAskRate(),
                Instant.now()
        );

        FxDeal savedDeal = fxDealRepository.save(deal);
        assertNotNull(savedDeal.getId());
        assertEquals(FxDeal.DealType.SPOT, savedDeal.getDealType());
    }
}
