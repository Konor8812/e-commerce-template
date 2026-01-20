package com.illia.service;


import com.illia.infra.enums.MessageBrokerType;
import com.illia.infra.config.properties.messaging.producer.destination.MessageDestination;

public interface MessageSender {

     MessageBrokerType getSenderType();

     void send(MessageDestination destination, String message);
}
