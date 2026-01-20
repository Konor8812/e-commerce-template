package com.illia.model.dto;

import java.util.List;
import java.util.UUID;

public record OrderDTO(UUID orderId,
                       Long customerId,
                       List<OrderItemDTO> items) {
}
