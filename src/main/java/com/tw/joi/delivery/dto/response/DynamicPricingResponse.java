package com.tw.joi.delivery.dto.response;

import com.tw.joi.delivery.domain.Promotion;

import java.math.BigDecimal;
import java.util.List;

public record DynamicPricingResponse(
        String productId,
        BigDecimal currentPrice,
        List<Promotion> promotions
) {
}
