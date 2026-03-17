package com.illia.orders.service.impl;

import com.illia.messaging.kafka.event.KafkaDomainEventEnvelope;
import com.illia.orders.data.repository.OrderOutboxRepository;
import com.illia.orders.data.repository.OrderRepository;
import com.illia.orders.enums.OrderEventType;
import com.illia.orders.enums.OrderStatus;
import com.illia.orders.mapper.OrderMapper;
import com.illia.orders.model.dto.OrderDTO;
import com.illia.orders.model.dto.OrderItemDTO;
import com.illia.orders.model.dto.request.CreateOrderRequest;
import com.illia.orders.model.entity.Order;
import com.illia.orders.model.entity.OrderItem;
import com.illia.orders.model.entity.OrderOutbox;
import com.illia.orders.model.entity.Product;
import com.illia.orders.model.event.OrderCreatedEvent;
import com.illia.orders.model.event.OrderItemEvent;
import com.illia.orders.service.OrderService;
import com.illia.orders.service.ProductService;
import com.illia.orders.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.illia.orders.enums.OrderEventType.ORDER_CREATED;

//todo: god class, split
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderOutboxRepository outboxRepository;
    private final ProductService productService;
    private final OrderMapper orderMapper;
    private final ObjectMapperUtils objectMapperUtils;

    @Transactional
    @Override
    public OrderDTO createOrder(Long customerId, CreateOrderRequest request) {
        var items = getOrderItems(request.items());
        var total = calculateOrderTotal(items);

        var order = Order.builder()
                .customerId(customerId)
                .status(OrderStatus.CREATED)
                .items(items)
                .totalAmount(total)
                .createdAt(Instant.now())
                .build();
        for (var item : items) {
            item.setOrder(order);
        }
        order = orderRepository.save(order);

        var eventContent = createEvent(ORDER_CREATED, order);

        var envelope = new KafkaDomainEventEnvelope(
                ORDER_CREATED.getEventName(),
                order.getId().toString(),
                Instant.now(),
                eventContent
        );

        var outbox = OrderOutbox.builder()
                .eventType(ORDER_CREATED.getEventName())
                .aggregateId(order.getId())
                .createdAt(Instant.now())
                .payload(objectMapperUtils.toJson(envelope))
                .published(false)
                .build();
        outboxRepository.save(outbox);
        return orderMapper.DTOFromEntity(order);
    }

    //    todo: move from here
    private OrderCreatedEvent createEvent(OrderEventType orderEventType, Order order) {
        return OrderCreatedEvent.builder()
                .orderId(order.getId())
                .eventType(orderEventType.getEventName())
                .customerId(order.getCustomerId())
                .occurredAt(Instant.now())
                .totalAmount(order.getTotalAmount())
                .items(order.getItems().stream().map(item -> OrderItemEvent.builder()
                                .productId(item.getProductId())
                                .productName(item.getProductName())
                                .quantity(item.getQuantity())
                                .unitPrice(item.getUnitPrice())
                                .totalPrice(item.getTotalPrice())
                                .build()
                        ).toList()
                )
                .build();
    }

    private BigDecimal calculateOrderTotal(List<OrderItem> items) {
        var total = BigDecimal.ZERO;
        for (var item : items) {
            total = total.add(item.getTotalPrice());
        }
        return total;
    }

    private List<OrderItem> getOrderItems(List<OrderItemDTO> items) {
        var itemIds = new ArrayList<Long>();
        for (var item : items) {
            itemIds.add(item.productId());
        }
        var productsMap = productService.findAllById(itemIds).stream()
                .collect(Collectors.toMap(Product::getId, p -> p));
        return items.stream()
                .map(itemDTO -> {
                    var product = productsMap.get(itemDTO.productId());
                    return OrderItem.builder()
                            .productId(product.getId())
                            .quantity(itemDTO.quantity())
                            .productName(product.getName())
                            .unitPrice(product.getPrice())
                            .totalPrice(product.getPrice().multiply(new BigDecimal(itemDTO.quantity())))
                            .build();
                })
                .collect(Collectors.toList());
    }
}
