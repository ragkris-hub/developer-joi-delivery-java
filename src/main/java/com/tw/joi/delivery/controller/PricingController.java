package com.tw.joi.delivery.controller;

import com.tw.joi.delivery.domain.GroceryProduct;
import com.tw.joi.delivery.dto.request.DynamicPricingRequest;
import com.tw.joi.delivery.dto.response.DynamicPricingResponse;
import com.tw.joi.delivery.service.PricingService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pricing")
@RequiredArgsConstructor
public class PricingController {

    private final PricingService pricingService;



    @PutMapping("/products/{productId}")
    public ResponseEntity<DynamicPricingResponse> updateDynamicPrice(
            @PathVariable String productId,
            @RequestBody DynamicPricingRequest request) {

        GroceryProduct product =
                pricingService.updateDynamicPricing(productId, request);

        DynamicPricingResponse response =
                new DynamicPricingResponse(
                        product.getProductId(),
                        product.getCurrentPrice(),
                        product.getPromotions()
                );

        return ResponseEntity.ok(response);
    }
}
