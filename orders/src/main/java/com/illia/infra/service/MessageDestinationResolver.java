package com.illia.infra.service;

import com.illia.model.event.DomainEvent;

public interface MessageDestinationResolver {

    Object resolveMessageDestination(DomainEvent event);
}
