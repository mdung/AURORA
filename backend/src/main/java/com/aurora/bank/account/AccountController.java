package com.aurora.bank.account;

import com.aurora.bank.shared.ApiResponse;
import com.aurora.bank.shared.OrganizationContextFilter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final BankAccountRepository accountRepository;

    public AccountController(BankAccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @GetMapping
    public ApiResponse<List<BankAccount>> getAccounts(@RequestParam(required = false) Long legalEntityId) {
        Long targetEntityId = legalEntityId != null ? legalEntityId : OrganizationContextFilter.getCurrentLegalEntityId();
        if (targetEntityId != null) {
            return ApiResponse.ok(accountRepository.findByLegalEntityId(targetEntityId));
        }
        return ApiResponse.ok(accountRepository.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<BankAccount> getAccountById(@PathVariable Long id) {
        BankAccount account = accountRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Account not found for ID: " + id));
        return ApiResponse.ok(account);
    }
}
