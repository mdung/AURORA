package com.aurora.bank.reporting;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportingController {

    @GetMapping("/templates")
    public ApiResponse<List<Map<String, String>>> getReportTemplates() {
        return ApiResponse.ok(List.of(
                Map.of("code", "REP-BAL-01", "name", "Account Balance Summary Report", "category", "Accounts"),
                Map.of("code", "REP-PAY-02", "name", "Payment & Settlement Audit Report", "category", "Payments"),
                Map.of("code", "REP-CASH-03", "name", "Cash Position & Forecasting Report", "category", "Treasury"),
                Map.of("code", "REP-FX-04", "name", "FX Exposure & Hedge Ratios", "category", "FX")
        ));
    }

    @GetMapping("/download/csv")
    public ResponseEntity<byte[]> downloadReportCsv(@RequestParam(defaultValue = "REP-BAL-01") String reportCode) {
        String csvContent = "ReportCode,GeneratedDate,Account,Currency,Balance\n" +
                reportCode + ",2026-08-22,VN00100188,VND,125450000000.00\n" +
                reportCode + ",2026-08-22,SG90081122,USD,4850000.00\n" +
                reportCode + ",2026-08-22,DE75500800,EUR,1420000.00\n";

        byte[] bytes = csvContent.getBytes(StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + reportCode + ".csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(bytes);
    }
}
