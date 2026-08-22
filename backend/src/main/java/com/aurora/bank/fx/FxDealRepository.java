package com.aurora.bank.fx;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FxDealRepository extends JpaRepository<FxDeal, Long> {
    Optional<FxDeal> findByDealReference(String dealReference);
}
