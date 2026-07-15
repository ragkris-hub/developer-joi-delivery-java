package com.tw.joi.delivery.dto.request;




import java.util.List;

public record ConfirmOrderRequest(

        List<OrderRequestItem> items
) {
}
