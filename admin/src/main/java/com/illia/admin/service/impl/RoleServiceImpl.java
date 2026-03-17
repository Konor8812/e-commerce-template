package com.illia.admin.service.impl;

import com.illia.admin.data.RoleRepository;
import com.illia.admin.model.entity.Role;
import com.illia.admin.model.request.roles.CreateRoleRequest;
import com.illia.admin.model.request.roles.UpdateRoleRequest;
import com.illia.admin.model.response.roles.*;
import com.illia.admin.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public CreateRoleResponse createRole(Long actorId, CreateRoleRequest request) {

        Role role = Role.builder()
                .name(request.name())
                .build();

        role = roleRepository.save(role);

        return new CreateRoleResponse(
                role.getId(),
                role.getName()
        );
    }

    @Override
    public UpdateRoleResponse updateRole(Long actorId, Long roleId, UpdateRoleRequest request) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        role.setName(request.name());

        roleRepository.save(role);

        return new UpdateRoleResponse(
                role.getId(),
                role.getName()
        );
    }

    @Override
    public GetRoleResponse getRoleById(Long roleId) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        return new GetRoleResponse(
                role.getId(),
                role.getName()
        );
    }

    @Override
    public GetAllRolesResponse getAllRoles() {

        List<GetRoleResponse> roles = roleRepository.findAll()
                .stream()
                .map(role -> new GetRoleResponse(
                        role.getId(),
                        role.getName()
                ))
                .toList();

        return new GetAllRolesResponse(roles);
    }

    @Override
    public void deleteRole(Long actorId, Long roleId) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        roleRepository.delete(role);
    }
}