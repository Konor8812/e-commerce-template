package com.illia.admin.model.response;

import com.illia.admin.model.UserDTO;

import java.util.List;

public class GetUsersByRoleResponse {

    private Long roleId;
    private String roleName;
    private List<UserDTO> users;
}
