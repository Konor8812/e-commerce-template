package com.illia.conversations.service;

import com.illia.conversations.model.dto.request.CreateConversationRequest;
import com.illia.conversations.model.dto.request.UpdateConversationStatusRequest;
import com.illia.conversations.model.entity.Conversation;
import org.springframework.data.domain.Page;

import java.time.Instant;
import java.util.UUID;

public interface ConversationService {

    Conversation createConversation(Long userId, CreateConversationRequest request);

    Page<Conversation> listConversations(Long userId, int page, int size);

    void assertConversationAccessible(Long userId, UUID conversationId);

    Conversation getConversation(Long userId, UUID conversationId);

    void updateStatus(Long userId, UUID conversationId, UpdateConversationStatusRequest request);

    void deleteConversation(Long userId, UUID conversationId);

    void registerNewMessage(UUID conversationId, Long senderId, Instant sentOn, UUID messageId);
}