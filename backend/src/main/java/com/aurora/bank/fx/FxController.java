package com.aurora.bank.fx;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/fx")
public class FxController {

    private final FxRateRepository fxRateRepository;
    private final FxDealRepository fxDealRepository;

    public FxController(FxRateRepository fxRateRepository, FxDealRepository fxDealRepository) {
        this.fxRateRepository = fxRateRepository;
        this.fxDealRepository = fxDealRepository;
    }

    @GetMapping("/rates")
    public ApiResponse<List<FxRate>> getRates() {
        return ApiResponse.ok(fxRateRepository.findAll());
    }

    @GetMapping("/deals")
    public ApiResponse<List<FxDeal>> getDeals() {
        return ApiResponse.ok(fxDealRepository.findAll());
    }

    @GetMapping("/exposures")
    public ApiResponse<Map<String, Object>> getExposures() {
        Map<String, Object> exposures = new HashMap<>();
        exposures.put("USD_NET_EXPOSURE", new BigDecimal("1250000.00"));
        exposures.put("EUR_NET_EXPOSURE", new BigDecimal("450000.00"));
        exposures.put("SGD_NET_EXPOSURE", new BigDecimal("320000.00"));
        exposures.put("HEDGED_PERCENTAGE", "65.5%");
        exposures.put("UNHEDGED_PERCENTAGE", "34.5%");
        return ApiResponse.ok(exposures);
    }

    @PostMapping("/deals")
    public ApiResponse<FxDeal> bookDeal(@RequestBody FxDeal deal) {
        deal.setDealReference("FX-" + System.currentTimeMillis() % 1000000);
        if (deal.getSettlementDate() == null) {
            deal.setSettlementDate(Instant.now());
        }
        FxDeal saved = fxDealRepository.save(deal);
        return ApiResponse.ok("FX Deal booked successfully", saved);
    }
}
