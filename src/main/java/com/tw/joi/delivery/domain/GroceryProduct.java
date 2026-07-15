package com.tw.joi.delivery.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GroceryProduct extends Product {

    private BigDecimal sellingPrice;
    private BigDecimal weight;

    private int expiryDate;

    private int threshold;

    private int availableStock;

    private BigDecimal discount;

    private GroceryStore store;
    private boolean dynamicPricingEnabled;
    private List<Promotion> promotions = new ArrayList<>();

    @Builder
    public GroceryProduct(String productId, String productName, BigDecimal mrp, Cart cart,
                          BigDecimal sellingPrice, BigDecimal weight, int expiryDate, int threshold,
                          int availableStock, GroceryStore store, BigDecimal discount,  boolean dynamicPricingEnabled) {
        super(productId, productName,  mrp);
        this.sellingPrice = sellingPrice;
        this.weight = weight;
        this.expiryDate = expiryDate;
        this.threshold = threshold;
        this.availableStock = availableStock;
        this.store = store;
        this.discount = discount;
        this.dynamicPricingEnabled = dynamicPricingEnabled;
    }
     public void updateDynamicPrice(BigDecimal newPrice) {
        if (!dynamicPricingEnabled) {
            throw new IllegalStateException(
                    "Dynamic pricing is not enabled for product: " + productId
            );
        }

        if (newPrice == null || newPrice.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Price must be greater than zero"
            );
        }

        this.sellingPrice = newPrice;
    }

    public void updatePromotions(List<Promotion> promotions) {
        this.promotions = promotions == null
                ? new ArrayList<>()
                : new ArrayList<>(promotions);
    }

    public BigDecimal getCurrentPrice() {
        return sellingPrice != null ? sellingPrice : mrp;
    }

}
