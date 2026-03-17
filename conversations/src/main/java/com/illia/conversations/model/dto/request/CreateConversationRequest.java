package com.illia.conversations.model.dto.request;

import com.illia.conversations.enums.ConversationType;

public record CreateConversationRequest(
        ConversationType type,
        Long sellerId,
        Long customerId,
        Long orderId,
        Long productId
) {}