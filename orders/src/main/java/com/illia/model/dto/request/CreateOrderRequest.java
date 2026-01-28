package com.illia.model.dto.request;

import com.illia.model.dto.OrderItemDTO;

import java.util.List;

public record CreateOrderRequest(List<OrderItemDTO> items) {
}
