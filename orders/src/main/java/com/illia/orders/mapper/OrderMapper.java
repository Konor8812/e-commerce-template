package com.illia.orders.mapper;

import com.illia.orders.enums.OrderEventType;
import com.illia.orders.model.dto.OrderDTO;
import com.illia.orders.model.dto.OrderItemDTO;
import com.illia.orders.model.dto.request.CreateOrderRequest;
import com.illia.orders.model.entity.Order;
import com.illia.orders.model.entity.OrderItem;
import com.illia.orders.model.event.OrderCreatedEvent;
import com.illia.orders.model.event.OrderItemEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    // REQUEST → ENTITY
    Order entityFromRequest(CreateOrderRequest request);

    // ENTITY → DTO
    OrderDTO DTOFromEntity(Order order);

    // ENTITY → EVENT
    @Mapping(target = "eventType", expression = "java(eventType.toString())")
    @Mapping(target = "occurredAt", expression = "java(java.time.Instant.now())")
    @Mapping(target = "orderId", source = "order.id")
    @Mapping(target = "customerId", source = "order.customerId")
    @Mapping(target = "totalAmount", source = "order.totalAmount")
    @Mapping(target = "items", source = "order.items")
    OrderCreatedEvent eventFromEntity(
            OrderEventType eventType,
            Order order
    );

    List<OrderItemEvent> toEventList(List<OrderItem> items);

    OrderItemEvent toEvent(OrderItem item);

    OrderItemDTO toDTO(OrderItem item);

}
