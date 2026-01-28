package com.illia.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "order_outbox")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderOutbox {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private String eventType;
    private UUID aggregateId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Object payload;

    private boolean published;
    private Instant createdAt;
    private Instant publishedAt;

    public void markPublished() {
        this.published = true;
        this.publishedAt = Instant.now();
    }
}
