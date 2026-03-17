package com.illia.conversations.data.repository;

import com.illia.conversations.model.entity.ConversationMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ConversationMessageRepository extends MongoRepository<ConversationMessage, UUID> {

    @Query("""
        {
            'conversationId': ?0,
            'deleted': false,
            'sentOn': { $lt: ?1 }
        }
    """)
    List<ConversationMessage> findMessagesBefore(
            UUID conversationId,
            Instant cursor,
            Pageable pageable
    );

    @Query("""
            {
              _id: ?0,
              conversationId: ?1,
              senderId: ?2,
              deleted: false
            }
            """)
    @Update("{ $set: { deleted: true } }")
    void softDeleteMessage(UUID messageId, UUID conversationId, Long userId);
}
