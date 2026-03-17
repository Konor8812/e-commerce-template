package com.illia.notifications.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.illia.messaging.event.DomainEvent;
import com.illia.messaging.kafka.consumer.KafkaEventHandler;
import com.illia.notifications.model.OrderCreatedEvent;
import com.illia.notifications.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderCreatedEventHandler implements KafkaEventHandler {

    private final ObjectMapper objectMapper;
    private final EmailService emailService;

    @Override
    public String supportedEventType() {
        return "order-created";
    }

    @Override
    public void handle(DomainEvent domainEvent) {
        System.out.println("Handling : " + domainEvent.getEventType());
        try {
            var event = objectMapper.convertValue(domainEvent.getContent(), OrderCreatedEvent.class);

            // TODO: fetch real email by customerId
            String customerEmail = "ignis.argon@gmail.com";

            emailService.sendOrderCreatedEmail(customerEmail, event);

        } catch (Exception e) {
            throw new RuntimeException("Failed to process OrderCreatedEvent", e);
        }
    }
}
