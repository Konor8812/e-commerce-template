package com.illia.admin.model.response.users;

import com.illia.admin.model.UserDTO;

import java.util.List;

public record GetAllUsersResponse(List<UserDTO> users) {
}
