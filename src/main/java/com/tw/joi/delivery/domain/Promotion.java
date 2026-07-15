package com.tw.joi.delivery.domain;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Promotion(
        PromotionType type,
        BigDecimal discountPercentage,
        LocalDateTime validFrom,
        LocalDateTime validTo
) {

    public boolean isActive(LocalDateTime currentTime) {
        if (type == PromotionType.BOGO) {
            return true;
        }

        if (validFrom == null || validTo == null) {
            return true;
        }

        return !currentTime.isBefore(validFrom)
                && !currentTime.isAfter(validTo);
    }
}
