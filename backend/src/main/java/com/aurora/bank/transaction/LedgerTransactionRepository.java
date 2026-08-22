package com.aurora.bank.transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LedgerTransactionRepository extends JpaRepository<LedgerTransaction, Long> {
    Optional<LedgerTransaction> findByTransactionRef(String transactionRef);

    @Query("SELECT DISTINCT t FROM LedgerTransaction t JOIN t.entries e WHERE e.accountNumber = :accountNumber ORDER BY t.timestamp DESC")
    List<LedgerTransaction> findByAccountNumber(@Param("accountNumber") String accountNumber);
}
