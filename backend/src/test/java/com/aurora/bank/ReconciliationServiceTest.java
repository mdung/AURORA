package com.aurora.bank;

import com.aurora.bank.reconciliation.ReconciliationRecord;
import com.aurora.bank.reconciliation.ReconciliationRepository;
import com.aurora.bank.shared.Currency;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
public class ReconciliationServiceTest {

    @Autowired
    private ReconciliationRepository reconciliationRepository;

    @Test
    @DisplayName("Verify Reconciliation Audit Record Storage & Match Status")
    void testReconciliationRecord() {
        ReconciliationRecord record = new ReconciliationRecord(
                "TXN-TEST-1001", "INV-2026-0001", "VA-VN-900001",
                new BigDecimal("50000000.00"), Currency.VND,
                ReconciliationRecord.MatchStatus.MATCHED, 99.5,
                "Automated high-confidence test reconciliation match"
        );

        ReconciliationRecord saved = reconciliationRepository.save(record);
        assertNotNull(saved.getId());
        assertEquals(ReconciliationRecord.MatchStatus.MATCHED, saved.getMatchStatus());
        assertEquals(99.5, saved.getConfidenceScore());
    }
}
