package com.tw.joi.delivery.dto.request;



public record OrderRequestItem(
        String productId,
      
        int quantity
) {
}
