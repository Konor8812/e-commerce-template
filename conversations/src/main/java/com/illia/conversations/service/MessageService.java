package com.illia.conversations.service;


import com.illia.conversations.model.dto.CursorPage;
import com.illia.conversations.model.dto.request.CreateConversationMessageRequest;
import com.illia.conversations.model.entity.ConversationMessage;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface MessageService {

    ConversationMessage createMessage(Long userId, UUID conversationId, CreateConversationMessageRequest request);

    List<ConversationMessage> getMessages(Long userId, UUID conversationId, Instant before, Integer pageSize);

    void deleteMessage(Long userId, UUID conversationId, UUID messageId);
}