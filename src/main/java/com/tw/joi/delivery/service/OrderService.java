package com.tw.joi.delivery.service;

import com.tw.joi.delivery.domain.GroceryProduct;
import com.tw.joi.delivery.domain.Order;
import com.tw.joi.delivery.domain.OrderItem;
import com.tw.joi.delivery.dto.request.ConfirmOrderRequest;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ProductService productService;
    private final PricingService pricingService;

    
    public Order confirmOrder(ConfirmOrderRequest request) {

        List<OrderItem> confirmedItems =
                request.items()
                        .stream()
                        .map(item -> {
                            GroceryProduct product =
                                    productService.fetchProduct(
                                            item.productId()
                                    );

                            BigDecimal unitPrice =
                                    product.getCurrentPrice();

                            BigDecimal finalLineTotal =
                                    pricingService.calculateLineTotal(
                                            product,
                                            item.quantity()
                                    );

                            return new OrderItem(
                                    product.getProductId(),
                                    product.getProductName(),
                                    item.quantity(),
                                    unitPrice,
                                    finalLineTotal
                            );
                        })
                        .toList();

        return Order.confirmed(confirmedItems);
    }
}
