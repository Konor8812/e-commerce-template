package com.illia.admin.service;

import com.illia.admin.model.request.roles.CreateRoleRequest;
import com.illia.admin.model.request.roles.UpdateRoleRequest;
import com.illia.admin.model.response.roles.CreateRoleResponse;
import com.illia.admin.model.response.roles.GetAllRolesResponse;
import com.illia.admin.model.response.roles.GetRoleResponse;
import com.illia.admin.model.response.roles.UpdateRoleResponse;

public interface RoleService {

    CreateRoleResponse createRole(Long actorId, CreateRoleRequest request);

    UpdateRoleResponse updateRole(Long actorId, Long roleId, UpdateRoleRequest request);

    GetRoleResponse getRoleById(Long roleId);

    GetAllRolesResponse getAllRoles();

    void deleteRole(Long actorId, Long roleId);

}