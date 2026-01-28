package com.illia.service.impl;

import com.illia.data.repository.OrderOutboxRepository;
import com.illia.data.repository.OrderRepository;
import com.illia.data.repository.ProductRepository;
import com.illia.enums.OrderStatus;
import com.illia.infra.enums.OrderEventType;
import com.illia.mapper.OrderMapper;
import com.illia.model.dto.OrderDTO;
import com.illia.model.dto.OrderItemDTO;
import com.illia.model.dto.request.CreateOrderRequest;
import com.illia.model.entity.Order;
import com.illia.model.entity.OrderItem;
import com.illia.model.entity.OrderOutbox;
import com.illia.model.entity.Product;
import com.illia.model.event.OrderCreatedEvent;
import com.illia.model.event.OrderItemEvent;
import com.illia.service.OrderService;
import com.illia.service.ProductService;
import com.illia.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.illia.infra.enums.OrderEventType.ORDER_CREATED;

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
        for(var item: items){
            item.setOrder(order);
        }
        order = orderRepository.save(order);

        var outbox = OrderOutbox.builder()
                .eventType(ORDER_CREATED.name())
                .aggregateId(order.getId())
                .createdAt(Instant.now())
                .payload(objectMapperUtils.toJson(createEvent(ORDER_CREATED, order)))
                .published(false)
                .build();
        outboxRepository.save(outbox);

        return orderMapper.DTOFromEntity(order);
    }

    private OrderCreatedEvent createEvent(OrderEventType orderEventType, Order order) {
        return OrderCreatedEvent.builder()
                .orderId(order.getId())
                .eventType(orderEventType.name())
                .customerId(order.getCustomerId())
                .occurredAt(Instant.now())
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
                .collect(Collectors.toMap(Product::getId, Function.identity()));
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
