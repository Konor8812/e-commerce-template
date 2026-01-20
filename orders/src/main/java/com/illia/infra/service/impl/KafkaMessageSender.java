package com.illia.infra.service.impl;

import com.illia.infra.config.properties.messaging.producer.destination.KafkaDestination;
import com.illia.infra.config.properties.messaging.producer.destination.MessageDestination;
import com.illia.infra.enums.MessageBrokerType;
import com.illia.infra.service.MessageSender;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KafkaMessageSender implements MessageSender {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Override
    public MessageBrokerType getSenderType() {
        return MessageBrokerType.KAFKA;
    }

    @Override
    public void send(MessageDestination destination, String message) {
        var kafkaDestination = (KafkaDestination) destination;
        kafkaTemplate.send(kafkaDestination.topic(), message);
    }
}
