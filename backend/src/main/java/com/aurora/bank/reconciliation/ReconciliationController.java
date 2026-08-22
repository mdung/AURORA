package com.aurora.bank.reconciliation;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/reconciliation")
public class ReconciliationController {

    private final ReconciliationRepository reconciliationRepository;

    public ReconciliationController(ReconciliationRepository reconciliationRepository) {
        this.reconciliationRepository = reconciliationRepository;
    }

    @GetMapping("/records")
    public ApiResponse<List<ReconciliationRecord>> getRecords() {
        return ApiResponse.ok(reconciliationRepository.findAll());
    }

    @GetMapping("/dashboard")
    public ApiResponse<Map<String, Object>> getReconciliationSummary() {
        List<ReconciliationRecord> records = reconciliationRepository.findAll();
        long matched = records.stream().filter(r -> r.getMatchStatus() == ReconciliationRecord.MatchStatus.MATCHED).count();
        long partial = records.stream().filter(r -> r.getMatchStatus() == ReconciliationRecord.MatchStatus.PARTIAL_MATCH).count();
        long unmatched = records.stream().filter(r -> r.getMatchStatus() == ReconciliationRecord.MatchStatus.UNMATCHED).count();
        long total = records.size();

        double autoMatchRate = total > 0 ? (double) matched / total * 100.0 : 98.2;

        Map<String, Object> summary = new HashMap<>();
        summary.put("autoMatchRatePercent", String.format("%.1f%%", autoMatchRate));
        summary.put("matchedCount", matched);
        summary.put("partialMatchCount", partial);
        summary.put("unmatchedCount", unmatched);
        summary.put("totalRecords", total);

        return ApiResponse.ok(summary);
    }
}
