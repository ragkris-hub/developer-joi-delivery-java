package com.tw.joi.delivery.service;
import com.tw.joi.delivery.domain.GroceryProduct;
import com.tw.joi.delivery.domain.Promotion;
import com.tw.joi.delivery.domain.PromotionType;
import com.tw.joi.delivery.dto.request.DynamicPricingRequest;
import com.tw.joi.delivery.dto.request.PromotionRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PricingService {

    private final ProductService productService;
    
      public GroceryProduct updateDynamicPricing(
            String productId,
            DynamicPricingRequest request) {

        GroceryProduct product = productService.fetchProduct(productId);

        product.updateDynamicPrice(request.price());

        List<Promotion> promotions = request.promotions() == null
                ? List.of()
                : request.promotions()
                    .stream()
                    .map(this::toPromotion)
                    .toList();

        product.updatePromotions(promotions);

        return product;
    }

    public BigDecimal calculateLineTotal(
            GroceryProduct product,
            int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }

        BigDecimal unitPrice = product.getCurrentPrice();

        List<Promotion> activePromotions = product.getPromotions();
              

        BigDecimal currentTotal =
                unitPrice.multiply(BigDecimal.valueOf(quantity));

        for (Promotion promotion : activePromotions) {
            currentTotal = applyPromotion(
                    promotion,
                    unitPrice,
                    quantity,
                    currentTotal
            );
        }

        return currentTotal.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal applyPromotion(
            Promotion promotion,
            BigDecimal unitPrice,
            int quantity,
            BigDecimal currentTotal) {

        return switch (promotion.type()) {
            case BOGO -> calculateBogoTotal(unitPrice, quantity);

            case FESTIVE_DISCOUNT, STORE_DISCOUNT ->
                    applyPercentageDiscount(
                            currentTotal,
                            promotion.discountPercentage()
                    );
        };
    }

    private BigDecimal calculateBogoTotal(
            BigDecimal unitPrice,
            int quantity) {

        int payableQuantity = (quantity + 1) / 2;

        return unitPrice.multiply(
                BigDecimal.valueOf(payableQuantity)
        );
    }

    private BigDecimal applyPercentageDiscount(
            BigDecimal amount,
            BigDecimal percentage) {

        if (percentage == null || percentage.signum() <= 0) {
            return amount;
        }

        BigDecimal discount =
                amount.multiply(percentage)
                        .divide(
                                BigDecimal.valueOf(100),
                                2,
                                RoundingMode.HALF_UP
                        );

        return amount.subtract(discount);
    }

    private int priority(PromotionType type) {
        return switch (type) {
            case BOGO -> 1;
            case FESTIVE_DISCOUNT -> 2;
            case STORE_DISCOUNT -> 3;
        };
    }

    private Promotion toPromotion(PromotionRequest request) {
        return new Promotion(
                request.type(),
                request.discountPercentage(),
                request.validFrom(),
                request.validTo()
        );
    }
}
