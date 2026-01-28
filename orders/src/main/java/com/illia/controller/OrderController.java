package com.illia.controller;

import com.illia.model.dto.OrderDTO;
import com.illia.model.dto.request.CreateOrderRequest;
import com.illia.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("")
    public ResponseEntity<OrderDTO> createOrder(@RequestHeader("User-Id") Long userId,
                                                @RequestBody CreateOrderRequest request) {
        return ResponseEntity.ok(orderService.createOrder(userId, request));
    }
}
