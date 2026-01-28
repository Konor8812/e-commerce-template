package com.illia.infra.service;

import com.illia.data.repository.OrderOutboxRepository;
import com.illia.model.entity.OrderOutbox;
import com.illia.model.event.DomainEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class OutboxPublisher {

    private final OrderOutboxRepository outboxRepository;
    private final EventPublisher eventPublisher;

    @Scheduled(fixedDelay = 1000)
    public void publish() {
        var events = outboxRepository.findByPublished(false);

        for (var outbox : events) {
            eventPublisher.publish(buildDomainEvent(outbox));
            outbox.markPublished();
        }
        outboxRepository.saveAll(events);
    }

    private DomainEvent buildDomainEvent(OrderOutbox outbox) {
        return new DomainEvent() {
            @Override
            public String eventType() {
                return outbox.getEventType();
            }

            @Override
            public Instant occurredAt() {
                return outbox.getCreatedAt();
            }

            @Override
            public Object getContent() {
                return outbox.getPayload();
            }
        };
    }
}
