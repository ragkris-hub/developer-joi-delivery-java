package com.tw.joi.delivery.service;


import com.tw.joi.delivery.domain.GroceryProduct;
import com.tw.joi.delivery.domain.Promotion;
import com.tw.joi.delivery.domain.PromotionType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class PricingServiceTest {

    private final PricingService pricingService =
            new PricingService(null);

    @Test
    void shouldApplyBogoPromotion() {
        GroceryProduct product = product();
        product.updatePromotions(List.of(
                new Promotion(
                        PromotionType.BOGO,
                        null,
                        null,
                        null
                )
        ));

        BigDecimal total =
                pricingService.calculateLineTotal(product, 2);

        assertThat(total)
                .isEqualByComparingTo("100.00");
    }

    @Test
    void shouldApplyFestiveDiscount() {
        GroceryProduct product = product();
        product.updatePromotions(List.of(
                new Promotion(
                        PromotionType.FESTIVE_DISCOUNT,
                        new BigDecimal("10"),
                        LocalDateTime.now().minusDays(1),
                        LocalDateTime.now().plusDays(1)
                )
        ));

        BigDecimal total =
                pricingService.calculateLineTotal(product, 1);

        assertThat(total)
                .isEqualByComparingTo("90.00");
    }

    private GroceryProduct product() {
        return new GroceryProduct(
                "product101",
                "Wheat Bread",
                new BigDecimal("100.00"),
               null,
                new BigDecimal("100.00"),
                new BigDecimal("0.00"),
                0,
                0,
                0,
                null,
                new BigDecimal("0.00"),
                true
        );
    }
}