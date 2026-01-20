package com.illia.infra.config.properties.messaging.producer.destination;

public record KafkaDestination(String topic) implements MessageDestination {}
