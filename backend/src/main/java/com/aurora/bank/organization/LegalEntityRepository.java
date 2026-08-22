package com.aurora.bank.organization;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LegalEntityRepository extends JpaRepository<LegalEntity, Long> {
    Optional<LegalEntity> findByCode(String code);
    List<LegalEntity> findByGroupId(Long groupId);
}
