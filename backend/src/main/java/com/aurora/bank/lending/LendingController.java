package com.aurora.bank.lending;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lending")
public class LendingController {

    private final CreditFacilityRepository facilityRepository;
    private final LoanAccountRepository loanRepository;

    public LendingController(CreditFacilityRepository facilityRepository, LoanAccountRepository loanRepository) {
        this.facilityRepository = facilityRepository;
        this.loanRepository = loanRepository;
    }

    @GetMapping("/facilities")
    public ApiResponse<List<CreditFacility>> getFacilities() {
        return ApiResponse.ok(facilityRepository.findAll());
    }

    @GetMapping("/loans")
    public ApiResponse<List<LoanAccount>> getLoans() {
        return ApiResponse.ok(loanRepository.findAll());
    }
}
