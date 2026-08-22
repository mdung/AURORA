package com.aurora.bank.lending;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LoanAccountRepository extends JpaRepository<LoanAccount, Long> {
    Optional<LoanAccount> findByLoanNumber(String loanNumber);
}
