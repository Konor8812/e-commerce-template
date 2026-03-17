package com.illia.conversations.controller;

import com.illia.conversations.mapper.ConversationMessageMapper;
import com.illia.conversations.model.dto.ConversationMessageDTO;
import com.illia.conversations.model.dto.CursorPage;
import com.illia.conversations.model.dto.request.CreateConversationMessageRequest;
import com.illia.conversations.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/v1/conversations/{conversationId}/messages")
@RequiredArgsConstructor
public class MessagesController {

    private final MessageService messageService;
    private final ConversationMessageMapper messageMapper;

    @GetMapping
    public ResponseEntity<CursorPage<ConversationMessageDTO>> getMessages(@RequestHeader("X-User-Id") Long userId,
                                                                          @PathVariable UUID conversationId,
                                                                          @RequestParam(required = false) Instant before,
                                                                          @RequestParam(required = false, defaultValue = "20") Integer pageSize) {
        var messages = messageService.getMessages(userId, conversationId, before, pageSize);

        var dtos = messages.stream().map(messageMapper::toDto).toList();
        var nextCursor = messages.isEmpty()
                ? null
                : messages.getLast().getSentOn();
        var hasMoreElements = messages.size() == pageSize;

        return ResponseEntity.ok(new CursorPage<>(dtos, nextCursor, hasMoreElements));
    }

    @PostMapping
    public ResponseEntity<ConversationMessageDTO> createMessage(@RequestHeader("X-User-Id") Long userId,
                                                                @PathVariable UUID conversationId,
                                                                @RequestBody CreateConversationMessageRequest request) {
        var message = messageService.createMessage(userId, conversationId, request);
        return ResponseEntity.ok(messageMapper.toDto(message));
    }

    @DeleteMapping("/{messageId}")
    public ResponseEntity<Void> deleteMessage(@RequestHeader("X-User-Id") Long userId,
                                              @PathVariable UUID conversationId,
                                              @PathVariable UUID messageId) {
        messageService.deleteMessage(userId, conversationId, messageId);
        return ResponseEntity.noContent().build();
    }
}