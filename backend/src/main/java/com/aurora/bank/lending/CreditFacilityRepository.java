package com.aurora.bank.lending;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CreditFacilityRepository extends JpaRepository<CreditFacility, Long> {
    Optional<CreditFacility> findByFacilityNumber(String facilityNumber);
}
