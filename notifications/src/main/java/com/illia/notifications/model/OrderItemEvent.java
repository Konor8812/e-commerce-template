package com.illia.notifications.model;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record OrderItemEvent(
        Long productId,
        String productName,
        BigDecimal unitPrice,
        Integer quantity,
        BigDecimal totalPrice
) {
}
