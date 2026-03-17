package com.illia.auth.data;

import com.illia.auth.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<User, Long> {
}
