package com.aurora.bank.reconciliation;

import org.springframework.data.jpa.repository.JpaRepository;
public interface ReconciliationRepository extends JpaRepository<ReconciliationRecord, Long> {}
