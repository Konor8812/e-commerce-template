package com.illia.conversations.model.dto.request;

import com.illia.conversations.enums.ConversationStatus;

public record UpdateConversationStatusRequest(
        ConversationStatus status
) {}