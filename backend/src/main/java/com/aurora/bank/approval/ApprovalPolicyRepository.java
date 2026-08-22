package com.aurora.bank.approval;

import com.aurora.bank.shared.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApprovalPolicyRepository extends JpaRepository<ApprovalPolicy, Long> {
    List<ApprovalPolicy> findByCurrencyAndActiveTrue(Currency currency);
}
