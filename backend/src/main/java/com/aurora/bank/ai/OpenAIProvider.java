package com.aurora.bank.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OpenAIProvider implements AIProvider {

    private final String apiKey;

    public OpenAIProvider(@Value("${aurora.ai.openai-key:}") String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String generateFinancialAdvice(String userPrompt, Long userId) {
        if (apiKey == null || apiKey.isBlank()) {
            return "OpenAI Provider is not configured. Falling back to AURORA Financial Intelligence Provider.";
        }
        return "[OpenAI Advisory Response] Analysis for request: " + userPrompt;
    }
}
