package com.illia.orders.service.impl;

import com.illia.messaging.event.DomainEvent;
import com.illia.messaging.service.producer.EventPublisher;
import com.illia.orders.data.repository.OrderOutboxRepository;
import com.illia.orders.model.entity.OrderOutbox;
import com.illia.orders.service.OutboxPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class OutboxPublisherImpl implements OutboxPublisher {

    private final OrderOutboxRepository outboxRepository;
    private final EventPublisher eventPublisher;

    // todo: at least once -> exactly once
    @Scheduled(fixedDelay = 1000)
    @Override
    public void publish() {
        var events = outboxRepository.findByPublished(false);
        for (var outbox : events) {
            eventPublisher.publish(buildDomainEvent(outbox));
            outbox.markPublished();
        }
        outboxRepository.saveAll(events);
    }

    //    todo: move to some external component
    private DomainEvent buildDomainEvent(OrderOutbox outbox) {
        return new DomainEvent() {
            @Override
            public String getEventType() {
                return outbox.getEventType();
            }

            @Override
            public String getId() {
                return outbox.getId().toString();
            }

            @Override
            public Instant getOccurredAt() {
                return outbox.getCreatedAt();
            }

            @Override
            public Object getContent() {
                return outbox.getPayload();
            }
        };
    }
}
