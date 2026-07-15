package com.tw.joi.delivery.domain;

import java.math.BigDecimal;

public record OrderItem(
        String productId,
        String productName,
        int quantity,
        BigDecimal unitPriceAtConfirmation,
        BigDecimal finalLineTotal
) {
}
