package com.aurora.bank.integration;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/integrations")
public class IntegrationController {

    @GetMapping("/connectors")
    public ApiResponse<List<Map<String, Object>>> getConnectors() {
        return ApiResponse.ok(List.of(
                Map.of("system", "SAP S/4HANA", "type", "ERP", "status", "CONNECTED", "protocol", "REST / SFTP", "lastSync", "10 minutes ago"),
                Map.of("system", "Oracle Financials Cloud", "type", "ERP", "status", "CONNECTED", "protocol", "REST API", "lastSync", "1 hour ago"),
                Map.of("system", "Microsoft Dynamics 365", "type", "ERP", "status", "DISCONNECTED", "protocol", "OData Webhook", "lastSync", "N/A")
        ));
    }
}
