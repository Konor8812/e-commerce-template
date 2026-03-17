package com.illia.conversations.data.repository;


import com.illia.conversations.enums.ConversationStatus;
import com.illia.conversations.model.entity.Conversation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface ConversationRepository extends MongoRepository<Conversation, UUID> {

    @Query("""
            {
              participants: ?0,
              deleted: false
            }
            """)
    Page<Conversation> findUserConversations(Long userId, Pageable pageable);

    @Query("""
            {
              _id: ?0,
              participants: ?1,
              deleted: false
            }
            """)
    Optional<Conversation> findAccessibleConversation(UUID conversationId, Long userId);

    boolean existsByIdAndParticipantsContains(UUID conversationId, Long userId);

    @Query("{ '_id': ?0, 'participants': ?1 }")
    @Update("{ '$set': { 'status': ?2, 'updatedOn': ?3, 'resolvedOn': ?4 } }")
    void updateConversationStatus(UUID conversationId,
                                  Long userId,
                                  ConversationStatus status,
                                  Instant updatedOn,
                                  Instant resolvedOn);

    @Query("{ '_id': ?0 }")
    @Update("""
            {
             '$set': {
               'lastMessageId': ?2,
               'lastMessageAt': ?3,
               'lastSenderId': ?1,
               'updatedOn': ?4
             },
             '$inc': {
               'customerUnreadCount': 1
             }
            }
            """)
    void registerSellerMessage(UUID conversationId,
                               Long senderId,
                               UUID messageId,
                               Instant sentOn,
                               Instant updatedOn);

    @Query("{ '_id': ?0 }")
    @Update("""
            {
             '$set': {
               'lastMessageId': ?2,
               'lastMessageAt': ?3,
               'lastSenderId': ?1,
               'updatedOn': ?4
             },
             '$inc': {
               'sellerUnreadCount': 1
             }
            }
            """)
    void registerCustomerMessage(UUID conversationId,
                                 Long senderId,
                                 UUID messageId,
                                 Instant sentOn,
                                 Instant updatedOn);


    @Query("""
            {
              _id: ?0,
              participants: ?1,
              deleted: false
            }
            """)
    @Update("{ $set: { deleted: true } }")
    void softDeleteConversation(UUID conversationId, Long userId);


}
