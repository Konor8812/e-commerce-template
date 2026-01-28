package com.illia.infra.config;

import com.illia.infra.enums.MessageBrokerType;
import com.illia.infra.service.MessageSender;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Configuration
@RequiredArgsConstructor
public class MessagingConfig {

    @Bean
    public Map<MessageBrokerType, MessageSender> messageSenders(List<MessageSender> senderList) {
        return senderList.stream()
                .collect(Collectors.toUnmodifiableMap(
                        MessageSender::getSenderType,
                        Function.identity()
                        )
                );
    }
}
