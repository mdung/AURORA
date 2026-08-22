package com.aurora.bank.entitlement;

import com.aurora.bank.shared.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ApprovalLimitRepository extends JpaRepository<ApprovalLimit, Long> {
    Optional<ApprovalLimit> findByRoleNameAndCurrency(String roleName, Currency currency);
}
