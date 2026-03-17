package com.illia.conversations.model.entity;

import com.illia.conversations.enums.ConversationStatus;
import com.illia.conversations.enums.ConversationType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "conversations")
@CompoundIndexes({
        @CompoundIndex(
                name = "participants_lastMessage_idx",
                def = "{'participants': 1, 'deleted': 1, 'lastMessageAt': -1}"
        )
})
public class Conversation {

    @Id
    private UUID id;

    private ConversationType type;

    private List<Long> participants;

    // optional if business logic still needs them
    private Long sellerId;
    private Long customerId;

    private ConversationStatus status;

    private Long orderId;
    private Long productId;

    private UUID lastMessageId;
    private Instant lastMessageAt;
    private Long lastSenderId;

    private int sellerUnreadCount;
    private int customerUnreadCount;

    private Instant createdOn;
    private Instant updatedOn;
    private Instant resolvedOn;

    private boolean deleted;
}