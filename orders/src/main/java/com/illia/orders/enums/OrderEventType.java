package com.illia.orders.enums;

import lombok.Getter;

@Getter
public enum OrderEventType {
    ORDER_CREATED("order-created"),
    ;

    private final String eventName;

    OrderEventType(String eventName) {
        this.eventName = eventName;
    }

}
