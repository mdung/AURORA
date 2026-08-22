package com.aurora.bank.tradefinance;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LetterOfCreditRepository extends JpaRepository<LetterOfCredit, Long> {
    Optional<LetterOfCredit> findByLcNumber(String lcNumber);
}
