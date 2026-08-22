package com.aurora.bank.administration;

import com.aurora.bank.seed.DatabaseSeeder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private final DatabaseSeeder databaseSeeder;

    public AdminController(DatabaseSeeder databaseSeeder) {
        this.databaseSeeder = databaseSeeder;
    }

    @PostMapping("/demo/reset")
    public ResponseEntity<Map<String, String>> resetDemoState() {
        try {
            databaseSeeder.run();
            return ResponseEntity.ok(Map.of("message", "Demo database re-seeded successfully to clean baseline state."));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
        }
    }
}
