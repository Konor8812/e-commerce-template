package com.illia.orders.service;

import com.illia.orders.model.dto.OrderDTO;
import com.illia.orders.model.dto.request.CreateOrderRequest;

public interface OrderService {
    OrderDTO createOrder(Long customerId, CreateOrderRequest request);
}
