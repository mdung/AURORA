package com.aurora.bank.ai;

import com.aurora.bank.account.BankAccount;
import com.aurora.bank.account.BankAccountRepository;
import com.aurora.bank.approval.ApprovalRepository;
import com.aurora.bank.approval.ApprovalRequest;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class MockAIProvider implements AIProvider {

    private final BankAccountRepository accountRepository;
    private final ApprovalRepository approvalRepository;

    public MockAIProvider(BankAccountRepository accountRepository, ApprovalRepository approvalRepository) {
        this.accountRepository = accountRepository;
        this.approvalRepository = approvalRepository;
    }

    @Override
    public String generateFinancialAdvice(String userPrompt, Long userId) {
        String lower = userPrompt.toLowerCase();

        if (lower.contains("usd") || lower.contains("exposure") || lower.contains("fx")) {
            return "AURORA Intelligence Analysis:\n\n• Your corporate net USD exposure is currently $1,250,000.00 USD.\n• 65.5% of your foreign currency exposure is hedged with forward contracts.\n• Recommendation: Consider booking a 30-day forward contract for the remaining $431,250 unhedged position to protect against USD/VND volatility.";
        }

        if (lower.contains("approval") || lower.contains("pending") || lower.contains("approve")) {
            List<ApprovalRequest> pending = approvalRepository.findByStatusOrderByCreatedAtDesc(ApprovalRequest.Status.PENDING);
            return "AURORA Intelligence Inbox Status:\n\n• You have " + pending.size() + " request(s) awaiting approval.\n• Largest request: PAY-2026-102 (3,000,000,000 VND for Strategic Equipment Purchase).\n• All maker-checker Segregation of Duties (SoD) rules have been pre-validated.";
        }

        if (lower.contains("low balance") || lower.contains("alert") || lower.contains("account")) {
            List<BankAccount> accounts = accountRepository.findAll();
            long low = accounts.stream().filter(a -> a.getAvailableBalance().compareTo(new BigDecimal("10000000")) < 0).count();
            return "AURORA Account Health Monitor:\n\n• " + accounts.size() + " total bank accounts evaluated across 3 legal entities.\n• " + low + " account(s) currently near threshold limits.\n• Liquidity sweep suggestion: Zero-balance sweep from Aurora Holdings Master VA to Aurora Singapore Pte Ltd.";
        }

        return "AURORA Executive Financial Assistant:\n\nBased on real-time ledger data:\n• Total consolidated liquidity: 158.45 Billion VND equivalent across 8 ISO currencies.\n• Auto-reconciliation accuracy rate: 98.2%.\n• Debt facility utilization: 35.0% ($3.5M used out of $10M total credit line).\n\nHow else can I assist your treasury team today?";
    }
}
