package com.tw.joi.delivery.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Order {

    private final String orderId;
    private final List<OrderItem> items;
    private final BigDecimal totalAmount;
    private final LocalDateTime confirmedAt;
    private final OrderStatus status;

    private Order(
            String orderId,
            List<OrderItem> items,
            BigDecimal totalAmount,
            LocalDateTime confirmedAt,
            OrderStatus status) {

        this.orderId = orderId;
        this.items = List.copyOf(items);
        this.totalAmount = totalAmount;
        this.confirmedAt = confirmedAt;
        this.status = status;
    }

    public static Order confirmed(List<OrderItem> items) {
        BigDecimal totalAmount =
                items.stream()
                        .map(OrderItem::finalLineTotal)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new Order(
                UUID.randomUUID().toString(),
                items,
                totalAmount,
                LocalDateTime.now(),
                OrderStatus.CONFIRMED
        );
    }

    public String getOrderId() {
        return orderId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getConfirmedAt() {
        return confirmedAt;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
