package com.illia.conversations.model.entity;

import com.illia.conversations.enums.MessageStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "conversation_messages")
@CompoundIndexes({
        @CompoundIndex(
                name = "conversation_deleted_sent_idx",
                def = "{'conversationId': 1, 'deleted': 1, 'sentOn': 1}"
        )
})
public class ConversationMessage {

    @Id
    private UUID id;

    private UUID conversationId;
    private Long senderId;
    private Instant sentOn;

    private MessageStatus status;

    private String text;

    private boolean deleted;

}
