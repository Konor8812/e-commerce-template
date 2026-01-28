package com.illia.model.event;


import java.time.Instant;

public interface DomainEvent {
    String eventType();
    Instant occurredAt();
    Object getContent();
}
