package com.aurora.bank.beneficiary;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {
    Optional<Beneficiary> findByAccountNumber(String accountNumber);
    List<Beneficiary> findByLegalEntityId(Long legalEntityId);
}
