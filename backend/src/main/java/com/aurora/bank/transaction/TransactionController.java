package com.aurora.bank.transaction;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private final LedgerTransactionRepository transactionRepository;

    public TransactionController(LedgerTransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @GetMapping
    public ApiResponse<List<LedgerTransaction>> getTransactions(@RequestParam(required = false) String accountNumber) {
        if (accountNumber != null && !accountNumber.isBlank()) {
            return ApiResponse.ok(transactionRepository.findByAccountNumber(accountNumber));
        }
        return ApiResponse.ok(transactionRepository.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<LedgerTransaction> getTransactionById(@PathVariable Long id) {
        return ApiResponse.ok(transactionRepository.findById(id).orElseThrow());
    }
}
