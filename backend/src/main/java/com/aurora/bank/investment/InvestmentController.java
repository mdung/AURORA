package com.aurora.bank.investment;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/investments")
public class InvestmentController {

    private final InvestmentRepository investmentRepository;

    public InvestmentController(InvestmentRepository investmentRepository) {
        this.investmentRepository = investmentRepository;
    }

    @GetMapping
    public ApiResponse<List<TreasuryInvestment>> getInvestments() {
        return ApiResponse.ok(investmentRepository.findAll());
    }
}
