package com.tw.joi.delivery.controller;

import com.tw.joi.delivery.domain.Order;
import com.tw.joi.delivery.dto.request.ConfirmOrderRequest;
import com.tw.joi.delivery.service.OrderService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @PostMapping("/confirm")
    public ResponseEntity<Order> confirmOrder(
            @RequestBody ConfirmOrderRequest request) {

        return ResponseEntity.ok(
                orderService.confirmOrder(request)
        );
    }
}
