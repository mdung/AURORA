package com.aurora.bank;

import com.aurora.bank.beneficiary.Beneficiary;
import com.aurora.bank.beneficiary.BeneficiaryRepository;
import com.aurora.bank.shared.Currency;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
public class BeneficiaryServiceTest {

    @Autowired
    private BeneficiaryRepository beneficiaryRepository;

    @Test
    @DisplayName("Verify Beneficiary Creation Lifecycle & Status Transitions")
    void testBeneficiaryLifecycle() {
        Beneficiary beneficiary = new Beneficiary(
                "Siemens Industrial AG",
                "DE89370400440532013000",
                "Deutsche Bank AG",
                "DEUTDEDDXXX",
                "ROUTING-DE-001",
                Currency.EUR,
                "Siemens DE",
                1L
        );
        beneficiary.setStatus(Beneficiary.BeneficiaryStatus.PENDING_APPROVAL);

        Beneficiary saved = beneficiaryRepository.save(beneficiary);
        assertNotNull(saved.getId());
        assertEquals(Beneficiary.BeneficiaryStatus.PENDING_APPROVAL, saved.getStatus());

        saved.setStatus(Beneficiary.BeneficiaryStatus.ACTIVE);
        Beneficiary updated = beneficiaryRepository.save(saved);
        assertEquals(Beneficiary.BeneficiaryStatus.ACTIVE, updated.getStatus());

        List<Beneficiary> activeBeneficiaries = beneficiaryRepository.findByLegalEntityId(1L);
        assertFalse(activeBeneficiaries.isEmpty());
    }
}
