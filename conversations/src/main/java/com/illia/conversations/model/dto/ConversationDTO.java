package com.illia.conversations.model.dto;

import com.illia.conversations.enums.ConversationStatus;
import com.illia.conversations.enums.ConversationType;

import java.time.Instant;
import java.util.UUID;

public record ConversationDTO(
        UUID id,
        ConversationType type,
        Long sellerId,
        Long customerId,
        ConversationStatus status,
        Long orderId,
        Long productId,
        UUID lastMessageId,
        Instant lastMessageAt,
        Long lastSenderId,
        int sellerUnreadCount,
        int customerUnreadCount,
        Instant createdOn,
        Instant updatedOn,
        Instant resolvedOn
) {}