package com.aurora.bank.liquidity;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/liquidity")
public class LiquidityController {

    @GetMapping("/sweep-rules")
    public ApiResponse<List<Map<String, Object>>> getSweepRules() {
        return ApiResponse.ok(List.of(
                Map.of("id", 1, "name", "Subsidiary VN -> Master Treasury Sweep", "type", "Zero Balancing", "sourceAccount", "VN00100188", "targetAccount", "SG90081122", "threshold", new BigDecimal("10000000000.00"), "active", true),
                Map.of("id", 2, "name", "Europe Sales Target Balancing", "type", "Target Balancing", "sourceAccount", "DE75500800", "targetAccount", "SG90081122", "threshold", new BigDecimal("500000.00"), "active", true)
        ));
    }

    @PostMapping("/simulate-sweep")
    public ApiResponse<Map<String, Object>> simulateSweep(@RequestBody Map<String, Object> req) {
        return ApiResponse.ok(Map.of(
                "simulationId", "SWEEP-SIM-9901",
                "estimatedTotalSweptVnd", new BigDecimal("15000000000.00"),
                "affectedAccountsCount", 3,
                "status", "SIMULATION_SUCCESS"
        ));
    }
}
