package com.aurora.bank;

import com.aurora.bank.lending.CreditFacility;
import com.aurora.bank.lending.CreditFacilityRepository;
import com.aurora.bank.shared.Currency;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
public class LendingServiceTest {

    @Autowired
    private CreditFacilityRepository creditFacilityRepository;

    @Test
    @DisplayName("Verify Credit Facility Approved Limits & Drawdown Capacity")
    void testCreditFacilityLimits() {
        CreditFacility facility = new CreditFacility(
                "FAC-USD-2026-99",
                "Revolving Credit Line",
                new BigDecimal("10000000.00"),
                new BigDecimal("3500000.00"),
                Currency.USD,
                new BigDecimal("5.25"),
                Instant.now().plus(365, ChronoUnit.DAYS)
        );

        CreditFacility saved = creditFacilityRepository.save(facility);
        assertNotNull(saved.getId());
        assertEquals("FAC-USD-2026-99", saved.getFacilityNumber());

        BigDecimal availableCapacity = saved.getTotalLimit().subtract(saved.getUsedLimit());
        assertEquals(new BigDecimal("6500000.00"), availableCapacity);
    }
}
