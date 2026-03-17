package com.illia.conversations.controller;

import com.illia.conversations.mapper.ConversationMapper;
import com.illia.conversations.model.dto.ConversationDTO;
import com.illia.conversations.model.dto.request.CreateConversationRequest;
import com.illia.conversations.model.dto.request.UpdateConversationStatusRequest;
import com.illia.conversations.service.ConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/v1/conversations")
@RequiredArgsConstructor
public class ConversationsController {

    private final ConversationService conversationService;
    private final ConversationMapper mapper;

    @GetMapping("/{conversationId}")
    public ResponseEntity<ConversationDTO> getConversation(@RequestHeader("X-User-Id") Long userId,
                                                           @PathVariable UUID conversationId) {
        var conversation =conversationService.getConversation(userId, conversationId);
        return ResponseEntity.ok(mapper.toDto(conversation));
    }

    @GetMapping
    public ResponseEntity<Page<ConversationDTO>> listConversations(@RequestHeader("X-User-Id") Long userId,
                                                                   @RequestParam(defaultValue = "0") int page,
                                                                   @RequestParam(defaultValue = "5") int size) {
        var conversationPage = conversationService.listConversations(userId, page, size);
        return ResponseEntity.ok(conversationPage.map(mapper::toDto));
    }

    @PostMapping
    public ResponseEntity<ConversationDTO> createConversation(@RequestHeader("X-User-Id") Long userId,
                                                              @RequestBody CreateConversationRequest request) {
        var conversation =conversationService.createConversation(userId, request);
        return ResponseEntity.ok(mapper.toDto(conversation));
    }

    @PatchMapping("/{conversationId}/status")
    public ResponseEntity<ConversationDTO> updateStatus(@RequestHeader("X-User-Id") Long userId,
                                                        @PathVariable UUID conversationId,
                                                        @RequestBody UpdateConversationStatusRequest request) {
        conversationService.updateStatus(userId, conversationId, request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{conversationId}")
    public ResponseEntity<Void> deleteConversation(@RequestHeader("X-User-Id") Long userId,
                                                   @PathVariable UUID conversationId) {
        conversationService.deleteConversation(userId, conversationId);
        return ResponseEntity.noContent().build();
    }
}