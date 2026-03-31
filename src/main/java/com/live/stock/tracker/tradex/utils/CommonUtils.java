package com.live.stock.tracker.tradex.utils;

import java.math.BigDecimal;

public class CommonUtils {

    public static BigDecimal toBigDecimal(String value) throws Exception {
        if (value == null || value.isBlank()) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            throw e;
        }
    }
}
