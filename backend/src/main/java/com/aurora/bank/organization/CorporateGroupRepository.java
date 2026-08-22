package com.aurora.bank.organization;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CorporateGroupRepository extends JpaRepository<CorporateGroup, Long> {
    Optional<CorporateGroup> findByCode(String code);
}
