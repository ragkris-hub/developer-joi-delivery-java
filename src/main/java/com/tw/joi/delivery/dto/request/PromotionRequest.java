package com.tw.joi.delivery.dto.request;

import com.tw.joi.delivery.domain.PromotionType;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PromotionRequest(

        
        PromotionType type,

        BigDecimal discountPercentage,

        LocalDateTime validFrom,

        LocalDateTime validTo
) {
}
