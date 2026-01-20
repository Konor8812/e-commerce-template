package com.illia.service.impl;

import com.illia.infra.enums.MessageBrokerType;
import com.illia.model.event.DomainEvent;
import com.illia.service.MessageSender;
import com.illia.service.EventPublisher;
import com.illia.service.utils.EventRoutingResolver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class EventPublisherImpl implements EventPublisher {

    private final EventRoutingResolver routingResolver;
    private final Map<MessageBrokerType, MessageSender> senders;

    @Override
    public void publish(DomainEvent event) {
        var routes = routingResolver.resolve(event.type());

        for (var route : routes) {
            var sender = senders.get(route.brokerType());
            sender.send(route.destination(), event.content());
        }
    }
}
