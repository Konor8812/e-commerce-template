package com.illia.admin.data;

import com.illia.admin.model.entity.Role;
import com.illia.admin.model.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);

}
