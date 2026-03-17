package com.illia.conversations.service.impl;

import com.illia.conversations.data.repository.ConversationRepository;
import com.illia.conversations.enums.ConversationStatus;
import com.illia.conversations.model.dto.request.CreateConversationRequest;
import com.illia.conversations.model.dto.request.UpdateConversationStatusRequest;
import com.illia.conversations.model.entity.Conversation;
import com.illia.conversations.service.ConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import static org.springframework.data.domain.Sort.Direction.DESC;

@Service
@RequiredArgsConstructor
public class ConversationServiceImpl implements ConversationService {

    private final ConversationRepository conversationRepository;

    @Override
    public Conversation createConversation(Long userId, CreateConversationRequest request) {
        if (!(Objects.equals(userId, request.customerId()) || Objects.equals(userId, request.sellerId()))) {
            throw new RuntimeException("Can't start such conversation");
        }
        var conversation = buildConversation(request);
        return conversationRepository.save(conversation);
    }

    @Override
    public Page<Conversation> listConversations(Long userId, int page, int size) {
        // todo: maybe remove hardcoding
        var pageable = PageRequest.of(page, size, Sort.by(DESC, "lastMessageAt"));

        return conversationRepository.findUserConversations(userId, pageable);
    }

    @Override
    public void assertConversationAccessible(Long userId, UUID conversationId) {
        if (!conversationRepository.existsByIdAndParticipantsContains(conversationId, userId)){
            throw new RuntimeException("Conversation cannot be accessed");
        }
    }

    @Override
    public Conversation getConversation(Long userId, UUID conversationId) {
        return conversationRepository
                .findAccessibleConversation(conversationId, userId)
                .orElseThrow();
    }

    @Override
    public void updateStatus(Long userId, UUID conversationId, UpdateConversationStatusRequest request) {
        conversationRepository.updateConversationStatus(
                conversationId,
                userId,
                request.status(),
                Instant.now(),
                request.status() == ConversationStatus.RESOLVED ? Instant.now() : null
        );
    }

    @Override
    public void deleteConversation(Long userId, UUID conversationId) {
        conversationRepository.softDeleteConversation(conversationId, userId);
    }


    // todo: To avoid the findById() call entirely, you can include sender validation inside the query:
    //
    //Example:
    //
    //{ "_id": conversationId, "sellerId": senderId }
    //
    //Then Mongo only updates if the sender matches the expected role.
    //
    //That removes another DB read.
    @Override
    public void registerNewMessage(UUID conversationId, Long senderId, Instant sentOn, UUID messageId) {
        var conversation = conversationRepository.findById(conversationId).orElseThrow();

        if (senderId.equals(conversation.getSellerId())) {
            conversationRepository.registerSellerMessage(conversationId, senderId, messageId, sentOn, Instant.now());
        } else {
            conversationRepository.registerCustomerMessage(conversationId, senderId, messageId, sentOn, Instant.now());
        }
    }

    private Conversation buildConversation(CreateConversationRequest request) {
        return Conversation.builder()
                .id(UUID.randomUUID())
                .type(request.type())
                .participants(List.of(request.sellerId(), request.customerId()))
                .sellerId(request.sellerId())
                .customerId(request.customerId())
                .productId(request.productId())
                .orderId(request.orderId())
                .status(ConversationStatus.OPEN)
                .createdOn(Instant.now())
                .updatedOn(Instant.now())
                .deleted(false)
                .build();
    }
}