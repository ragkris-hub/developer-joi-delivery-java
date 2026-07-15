package com.tw.joi.delivery.dto.request;



import java.math.BigDecimal;
import java.util.List;

public record DynamicPricingRequest(

        
        BigDecimal price,

        List<PromotionRequest> promotions
) {
}
