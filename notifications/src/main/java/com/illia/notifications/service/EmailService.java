package com.illia.notifications.service;

import com.illia.notifications.model.OrderCreatedEvent;

public interface EmailService {
    void sendOrderCreatedEmail(String to, OrderCreatedEvent event);
}
