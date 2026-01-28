package com.illia.infra.service;


import com.illia.infra.config.properties.messaging.producer.destination.MessageDestination;
import com.illia.infra.enums.MessageBrokerType;

public interface MessageSender {

     MessageBrokerType getSenderType();

     void send(MessageDestination destination, Object message);
}
