package com.illia.infra.service.utils;

import com.illia.infra.config.properties.messaging.producer.destination.MessageDestination;
import com.illia.infra.enums.MessageBrokerType;

public record ResolvedRoute(
        MessageBrokerType brokerType,
        MessageDestination destination
) {}
