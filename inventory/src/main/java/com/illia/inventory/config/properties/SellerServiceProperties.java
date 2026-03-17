package com.illia.inventory.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "sellers-service")
public record SellerServiceProperties(String baseUrl,
                                      String checkExistenceUrl) {
}
