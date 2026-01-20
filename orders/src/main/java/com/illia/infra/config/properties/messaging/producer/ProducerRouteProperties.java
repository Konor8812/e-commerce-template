package com.illia.infra.config.properties.messaging.producer;

import com.illia.infra.config.properties.messaging.producer.destination.MessageDestination;

public interface ProducerRouteProperties {

    MessageDestination getDestination();
}
