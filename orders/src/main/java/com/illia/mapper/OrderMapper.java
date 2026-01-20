package com.illia.mapper;

import com.illia.infra.enums.OrderEventType;
import com.illia.model.dto.OrderDTO;
import com.illia.model.dto.request.CreateOrderRequest;
import com.illia.model.entity.Order;
import com.illia.model.event.DomainEvent;

public interface OrderMapper {

    Order entityFromRequest(CreateOrderRequest request);

    OrderDTO DTOFromEntity(Order order);

    DomainEvent eventFromEntity(OrderEventType orderEventType, Order order);
}
