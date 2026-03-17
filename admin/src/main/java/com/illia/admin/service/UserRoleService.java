package com.illia.admin.service;

import com.illia.admin.model.request.AssignRoleRequest;
import com.illia.admin.model.request.RevokeRoleRequest;
import com.illia.admin.model.response.GetUsersByRoleResponse;

public interface UserRoleService {

    void assignRole(Long actorId, AssignRoleRequest request);

    void revokeRole(Long actorId, RevokeRoleRequest request);

    GetUsersByRoleResponse getUsersByRole(Long roleId);
}
