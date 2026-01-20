package com.illia.infra.config.properties.messaging.producer;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProducerConfig {
    private List<KafkaProducerRouteProperties> kafka = List.of();
}
