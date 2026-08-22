package com.aurora.bank.ai;

import com.aurora.bank.identity.User;
import com.aurora.bank.shared.ApiResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/ai/assistant")
public class AuroraAssistantController {

    private final MockAIProvider mockAIProvider;

    public AuroraAssistantController(MockAIProvider mockAIProvider) {
        this.mockAIProvider = mockAIProvider;
    }

    @PostMapping("/chat")
    public ApiResponse<Map<String, String>> chat(
            @RequestBody Map<String, String> body,
            @AuthenticationPrincipal User user
    ) {
        String prompt = body.getOrDefault("prompt", "Summarize treasury position");
        Long userId = user != null ? user.getId() : 1L;
        String response = mockAIProvider.generateFinancialAdvice(prompt, userId);

        return ApiResponse.ok(Map.of(
                "prompt", prompt,
                "response", response,
                "disclaimer", "AURORA Assistant recommendations are advisory only and require user confirmation."
        ));
    }
}
