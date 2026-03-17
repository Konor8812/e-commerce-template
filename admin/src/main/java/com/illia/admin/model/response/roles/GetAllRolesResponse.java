package com.illia.admin.model.response.roles;

import com.illia.admin.model.RoleDTO;

import java.util.List;

public record GetAllRolesResponse(List<RoleDTO> roles) {
}
