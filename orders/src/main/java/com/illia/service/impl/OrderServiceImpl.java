package com.illia.service.impl;

import com.illia.data.repository.OrderOutboxRepository;
import com.illia.data.repository.OrderRepository;
import com.illia.mapper.OrderMapper;
import com.illia.model.dto.OrderDTO;
import com.illia.model.dto.request.CreateOrderRequest;
import com.illia.service.EventPublisher;
import com.illia.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.illia.infra.enums.OrderEventType.ORDER_CREATED;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repository;
    private final OrderOutboxRepository outboxRepository;
    private final EventPublisher eventPublisher;
    private final OrderMapper orderMapper;

    @Override
    public OrderDTO createOrder(CreateOrderRequest request) {
        var order = orderMapper.entityFromRequest(request);
        order = repository.save(order);

        var event = orderMapper.eventFromEntity(ORDER_CREATED, order);
        eventPublisher.publish(event);

        return orderMapper.DTOFromEntity(order);
    }
}
