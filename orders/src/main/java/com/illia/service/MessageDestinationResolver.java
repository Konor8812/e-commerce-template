package com.illia.service;

import com.illia.model.event.DomainEvent;

public interface MessageDestinationResolver {

    Object resolveMessageDestination(DomainEvent event);
}
