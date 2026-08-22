package com.aurora.bank.investment;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InvestmentRepository extends JpaRepository<TreasuryInvestment, Long> {
    Optional<TreasuryInvestment> findByDealReference(String dealReference);
}
