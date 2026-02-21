package com.illia.orders.model.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record OrderDTO(UUID id,
                       Long customerId,
                       BigDecimal totalAmount,
                       List<OrderItemDTO> items) {
}
