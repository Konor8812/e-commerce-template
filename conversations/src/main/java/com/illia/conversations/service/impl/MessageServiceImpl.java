package com.illia.conversations.service.impl;

import com.illia.conversations.data.repository.ConversationMessageRepository;
import com.illia.conversations.data.repository.ConversationRepository;
import com.illia.conversations.enums.MessageStatus;
import com.illia.conversations.mapper.ConversationMessageMapper;
import com.illia.conversations.model.dto.ConversationMessageDTO;
import com.illia.conversations.model.dto.CursorPage;
import com.illia.conversations.model.dto.request.CreateConversationMessageRequest;
import com.illia.conversations.model.entity.ConversationMessage;
import com.illia.conversations.service.ConversationService;
import com.illia.conversations.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final ConversationService conversationService;
    private final ConversationMessageRepository messageRepository;


    @Override
    public ConversationMessage createMessage(Long userId,
                                                UUID conversationId,
                                                CreateConversationMessageRequest request) {
        conversationService.assertConversationAccessible(userId, conversationId);

        var message = buildConversationMessage(conversationId, userId, request);

        messageRepository.save(message);

        conversationService.registerNewMessage(
                conversationId,
                userId,
                message.getSentOn(),
                message.getId()
        );

        return message;
    }

    @Override
    public List<ConversationMessage> getMessages(Long userId,
                                                          UUID conversationId,
                                                          Instant before,
                                                          Integer pageSize) {
        conversationService.assertConversationAccessible(userId, conversationId);
        var cursor = before != null ? before : Instant.now();

        return messageRepository.findMessagesBefore(
                conversationId,
                cursor,
                // todo: maybe get rid of hardcoding
                PageRequest.of(0, pageSize, Sort.by(Sort.Direction.DESC, "sentOn"))
        );
    }

    @Override
    public void deleteMessage(Long userId, UUID conversationId, UUID messageId) {
        messageRepository.softDeleteMessage(messageId, conversationId, userId);
    }

    private ConversationMessage buildConversationMessage(UUID conversationId,
                                                         Long senderId,
                                                         CreateConversationMessageRequest request) {
        return ConversationMessage.builder()
                .id(UUID.randomUUID())
                .conversationId(conversationId)
                .senderId(senderId)
                .text(request.text())
                .status(MessageStatus.SENT)
                .sentOn(Instant.now())
                .deleted(false)
                .build();
    }
}