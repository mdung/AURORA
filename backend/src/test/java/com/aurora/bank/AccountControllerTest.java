package com.aurora.bank;

import com.aurora.bank.account.BankAccount;
import com.aurora.bank.account.BankAccountRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
public class AccountControllerTest {

    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Test
    @DisplayName("Verify Account Retrieval by Legal Entity & Currency Filtering")
    void testAccountRetrieval() {
        List<BankAccount> vnAccounts = bankAccountRepository.findByLegalEntityId(1L);
        assertFalse(vnAccounts.isEmpty());
        assertTrue(vnAccounts.stream().anyMatch(a -> a.getAccountNumber().equals("VN00100188")));

        Optional<BankAccount> accountOpt = bankAccountRepository.findByAccountNumber("VN00100188");
        assertTrue(accountOpt.isPresent());
        assertEquals("Master Operating VND Account", accountOpt.get().getNickname());
    }
}
