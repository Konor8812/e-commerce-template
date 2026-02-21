package com.illia.orders.data.repository;

import com.illia.orders.model.entity.OrderOutbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrderOutboxRepository extends JpaRepository<OrderOutbox, UUID> {

    List<OrderOutbox> findByPublished(boolean published);
}
