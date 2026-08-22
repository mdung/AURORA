package com.aurora.bank.ai;

public interface AIProvider {
    String generateFinancialAdvice(String userPrompt, Long userId);
}
