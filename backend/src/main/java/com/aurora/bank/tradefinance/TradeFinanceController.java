package com.aurora.bank.tradefinance;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trade-finance")
public class TradeFinanceController {

    private final LetterOfCreditRepository lcRepository;

    public TradeFinanceController(LetterOfCreditRepository lcRepository) {
        this.lcRepository = lcRepository;
    }

    @GetMapping("/letters-of-credit")
    public ApiResponse<List<LetterOfCredit>> getLettersOfCredit() {
        return ApiResponse.ok(lcRepository.findAll());
    }
}
