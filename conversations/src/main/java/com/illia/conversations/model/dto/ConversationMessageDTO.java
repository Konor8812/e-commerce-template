package com.illia.conversations.model.dto;

import com.illia.conversations.enums.MessageStatus;

import java.time.Instant;
import java.util.UUID;

public record ConversationMessageDTO(
        UUID id,
        UUID conversationId,
        Long senderId,
        String text,
        MessageStatus status,
        Instant sentOn
) {}