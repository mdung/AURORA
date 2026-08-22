package com.aurora.bank.payment;

import com.aurora.bank.entitlement.ApprovalLimit;
import com.aurora.bank.entitlement.ApprovalLimitRepository;
import com.aurora.bank.shared.Currency;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class PaymentLimitEngine {

    public static final BigDecimal DEFAULT_SINGLE_TRANSACTION_LIMIT = new BigDecimal("10000000000.00"); // 10B VND
    public static final BigDecimal DEFAULT_DAILY_LIMIT = new BigDecimal("50000000000.00"); // 50B VND

    private final ApprovalLimitRepository limitRepository;

    public PaymentLimitEngine(ApprovalLimitRepository limitRepository) {
        this.limitRepository = limitRepository;
    }

    public void validateLimits(String roleName, BigDecimal amount, Currency currency) {
        BigDecimal singleLimit = DEFAULT_SINGLE_TRANSACTION_LIMIT;
        BigDecimal dailyLimit = DEFAULT_DAILY_LIMIT;

        if (roleName != null && limitRepository != null) {
            Optional<ApprovalLimit> dbLimit = limitRepository.findByRoleNameAndCurrency(roleName, currency);
            if (dbLimit.isPresent()) {
                if (dbLimit.get().getSingleTransactionLimit() != null) {
                    singleLimit = dbLimit.get().getSingleTransactionLimit();
                }
                if (dbLimit.get().getDailyLimit() != null) {
                    dailyLimit = dbLimit.get().getDailyLimit();
                }
            }
        }

        if (amount.compareTo(singleLimit) > 0) {
            throw new IllegalArgumentException(
                    "Payment amount " + amount + " " + currency + " exceeds single transaction limit of " + singleLimit + " " + currency
            );
        }

        if (amount.compareTo(dailyLimit) > 0) {
            throw new IllegalArgumentException(
                    "Payment amount " + amount + " " + currency + " exceeds daily cumulative limit of " + dailyLimit + " " + currency
            );
        }
    }
}
