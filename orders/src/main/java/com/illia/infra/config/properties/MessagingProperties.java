package com.illia.infra.config.properties;

import com.illia.infra.config.properties.messaging.producer.ProducerConfig;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "messaging")
@Getter
@Setter
public class MessagingProperties {

    private Map<String, ProducerConfig> producers;
}