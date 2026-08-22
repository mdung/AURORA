package com.aurora.bank;

import com.aurora.bank.shared.Currency;
import com.aurora.bank.tradefinance.LetterOfCredit;
import com.aurora.bank.tradefinance.LetterOfCreditRepository;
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
public class TradeFinanceServiceTest {

    @Autowired
    private LetterOfCreditRepository letterOfCreditRepository;

    @Test
    @DisplayName("Verify Letter of Credit (LC) Issuance & Status Validation")
    void testLetterOfCreditIssuance() {
        LetterOfCredit lc = new LetterOfCredit(
                "LC-2026-999",
                "Aurora Vietnam Ltd",
                "Siemens Industrial AG",
                "Standard Chartered Singapore",
                new BigDecimal("500000.00"),
                Currency.USD,
                LetterOfCredit.LcStatus.ISSUED,
                Instant.now().plus(180, ChronoUnit.DAYS),
                Instant.now(),
                "Irrevocable Commercial Trade LC"
        );

        LetterOfCredit saved = letterOfCreditRepository.save(lc);
        assertNotNull(saved.getId());
        assertEquals(LetterOfCredit.LcStatus.ISSUED, saved.getStatus());
        assertEquals("LC-2026-999", saved.getLcNumber());
    }
}
