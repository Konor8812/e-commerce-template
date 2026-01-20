package com.illia.infra.service.utils;

import java.util.List;

public interface EventRoutingResolver {
    List<ResolvedRoute> resolve(String event);
}
