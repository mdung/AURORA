package com.aurora.bank.identity;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user/preferences")
public class UserPreferencesController {

    private final UserRepository userRepository;

    public UserPreferencesController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getPreferences(@RequestParam(defaultValue = "accountant@aurora-demo.com") String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        Map<String, Object> prefs = new HashMap<>();
        if (user != null) {
            prefs.put("preferredLanguage", user.getPreferredLanguage() != null ? user.getPreferredLanguage() : "EN");
            prefs.put("preferredTheme", user.getPreferredTheme() != null ? user.getPreferredTheme() : "DARK");
            prefs.put("timezone", user.getTimezone() != null ? user.getTimezone() : "Asia/Ho_Chi_Minh");
            prefs.put("sidebarDensity", "COMPACT");
            prefs.put("defaultLandingPage", "/");
            prefs.put("favoriteMenu", List.of("/", "/accounts", "/payments", "/approvals"));
            prefs.put("numberFormat", "#,##0.00");
            prefs.put("widgetLayout", Map.of(
                    "cashPosition", true,
                    "cashflow", true,
                    "pendingApprovals", true,
                    "fxRates", true
            ));
        } else {
            prefs.put("preferredLanguage", "EN");
            prefs.put("preferredTheme", "DARK");
            prefs.put("timezone", "Asia/Ho_Chi_Minh");
            prefs.put("sidebarDensity", "COMPACT");
        }
        return ResponseEntity.ok(prefs);
    }

    @PutMapping
    public ResponseEntity<Map<String, Object>> updatePreferences(
            @RequestParam(defaultValue = "accountant@aurora-demo.com") String email,
            @RequestBody Map<String, Object> payload
    ) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null) {
            if (payload.containsKey("preferredLanguage")) {
                user.setPreferredLanguage((String) payload.get("preferredLanguage"));
            }
            if (payload.containsKey("preferredTheme")) {
                user.setPreferredTheme((String) payload.get("preferredTheme"));
            }
            if (payload.containsKey("timezone")) {
                user.setTimezone((String) payload.get("timezone"));
            }
            userRepository.save(user);
        }
        return ResponseEntity.ok(payload);
    }
}
