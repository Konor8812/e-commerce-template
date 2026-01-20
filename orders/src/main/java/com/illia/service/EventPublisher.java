package com.illia.service;

import com.illia.model.event.DomainEvent;

public interface EventPublisher {
    void publish(DomainEvent event);
}
