package com.illia.model.dto.request;

import com.illia.model.dto.OrderItemDTO;

import java.math.BigDecimal;
import java.util.List;

public record CreateOrderRequest(Long customerId,
                                 List<OrderItemDTO> items) {
}
