package com.illia.service;

import com.illia.model.dto.OrderDTO;
import com.illia.model.dto.request.CreateOrderRequest;

public interface OrderService {
    OrderDTO createOrder(Long customerId, CreateOrderRequest request);
}
