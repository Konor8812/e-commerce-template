package com.illia.infra.service.impl;

import com.illia.infra.config.properties.MessagingProperties;
import com.illia.infra.enums.MessageBrokerType;
import com.illia.infra.service.utils.EventRoutingResolver;
import com.illia.infra.service.utils.ResolvedRoute;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EventRoutingResolverImpl implements EventRoutingResolver {

    private final MessagingProperties properties;

    @Override
    public List<ResolvedRoute> resolve(String eventType) {
        var config = properties.getProducers().get(eventType);
        if (config == null) {
            return List.of();
        }

        var routes = new ArrayList<ResolvedRoute>();

        config.getKafka().forEach(r ->
                routes.add(new ResolvedRoute(MessageBrokerType.KAFKA, r.getDestination()))
        );

        return routes;
    }
}
