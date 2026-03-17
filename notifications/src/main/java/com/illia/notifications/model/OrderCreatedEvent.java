package com.illia.notifications.model;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Builder
public record OrderCreatedEvent(
        String eventType,
        UUID orderId,
        Long customerId,
        BigDecimal totalAmount,
        List<OrderItemEvent> items,
        Instant occurredAt
) {
}

