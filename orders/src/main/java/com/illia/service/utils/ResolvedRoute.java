package com.illia.service.utils;

import com.illia.infra.enums.MessageBrokerType;
import com.illia.infra.config.properties.messaging.producer.destination.MessageDestination;

public record ResolvedRoute(
        MessageBrokerType brokerType,
        MessageDestination destination
) {}
