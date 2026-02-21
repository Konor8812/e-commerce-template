package com.illia.orders.controller;

import com.illia.orders.model.dto.OrderDTO;
import com.illia.orders.model.dto.request.CreateOrderRequest;
import com.illia.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("")
    public ResponseEntity<OrderDTO> createOrder(@RequestHeader("user-id") Long userId,
                                                @RequestBody CreateOrderRequest request) {
        return ResponseEntity.ok(orderService.createOrder(userId, request));
    }
}
