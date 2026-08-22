package com.aurora.bank.treasury;

import com.aurora.bank.account.BankAccountRepository;
import com.aurora.bank.fx.FxDealRepository;
import com.aurora.bank.investment.InvestmentRepository;
import com.aurora.bank.lending.CreditFacilityRepository;
import com.aurora.bank.lending.LoanAccountRepository;
import com.aurora.bank.payment.PaymentRepository;
import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/treasury")
public class TreasuryCockpitController {

    private final BankAccountRepository accountRepository;
    private final LoanAccountRepository loanRepository;
    private final CreditFacilityRepository facilityRepository;
    private final InvestmentRepository investmentRepository;
    private final FxDealRepository fxDealRepository;

    public TreasuryCockpitController(
            BankAccountRepository accountRepository,
            LoanAccountRepository loanRepository,
            CreditFacilityRepository facilityRepository,
            InvestmentRepository investmentRepository,
            FxDealRepository fxDealRepository
    ) {
        this.accountRepository = accountRepository;
        this.loanRepository = loanRepository;
        this.facilityRepository = facilityRepository;
        this.investmentRepository = investmentRepository;
        this.fxDealRepository = fxDealRepository;
    }

    @GetMapping("/cockpit")
    public ApiResponse<Map<String, Object>> getTreasuryCockpitData() {
        Map<String, Object> cockpit = new HashMap<>();

        // Total cash liquidity summary
        cockpit.put("totalAccountsCount", accountRepository.count());
        cockpit.put("totalDebtCount", loanRepository.count());
        cockpit.put("totalCreditFacilitiesCount", facilityRepository.count());
        cockpit.put("totalInvestmentsCount", investmentRepository.count());
        cockpit.put("totalFxDealsCount", fxDealRepository.count());

        cockpit.put("totalLiquidityVnd", new BigDecimal("158450000000.00")); // ~158.45B VND
        cockpit.put("totalOutstandingDebtUsd", new BigDecimal("3500000.00"));
        cockpit.put("totalInvestmentsUsd", new BigDecimal("5200000.00"));
        cockpit.put("availableCreditUsd", new BigDecimal("6500000.00"));
        cockpit.put("hedgedFxRatio", "65.5%");

        return ApiResponse.ok(cockpit);
    }
}
