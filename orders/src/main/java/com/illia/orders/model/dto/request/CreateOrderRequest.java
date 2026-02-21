package com.illia.orders.model.dto.request;

import com.illia.orders.model.dto.OrderItemDTO;

import java.util.List;

public record CreateOrderRequest(List<OrderItemDTO> items) {
}
