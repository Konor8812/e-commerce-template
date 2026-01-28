package com.illia.infra.config.properties.messaging.producer;

import com.illia.infra.config.properties.messaging.producer.destination.KafkaDestination;
import com.illia.infra.config.properties.messaging.producer.destination.MessageDestination;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "kafka")
public record KafkaProducerRouteProperties(String topic) implements ProducerRouteProperties {

    @Override
    public KafkaDestination getDestination() {
        return new KafkaDestination(topic);
    }
}