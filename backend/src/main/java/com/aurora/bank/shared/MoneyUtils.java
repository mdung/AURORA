package com.aurora.bank.shared;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MoneyUtils {

    public static final RoundingMode DEFAULT_ROUNDING = RoundingMode.HALF_EVEN;

    public static BigDecimal zero() {
        return BigDecimal.ZERO.setScale(2, DEFAULT_ROUNDING);
    }

    public static BigDecimal format(BigDecimal amount) {
        if (amount == null) return zero();
        return amount.setScale(2, DEFAULT_ROUNDING);
    }

    public static BigDecimal of(double value) {
        return BigDecimal.valueOf(value).setScale(2, DEFAULT_ROUNDING);
    }

    public static BigDecimal of(String value) {
        return new BigDecimal(value).setScale(2, DEFAULT_ROUNDING);
    }

    public static boolean isPositive(BigDecimal amount) {
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }

    public static boolean isGreaterThanOrEqual(BigDecimal val1, BigDecimal val2) {
        if (val1 == null || val2 == null) return false;
        return val1.compareTo(val2) >= 0;
    }
}
