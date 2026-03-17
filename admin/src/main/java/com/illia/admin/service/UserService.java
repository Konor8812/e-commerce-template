package com.illia.admin.service;

import com.illia.admin.model.request.users.CreateUserRequest;
import com.illia.admin.model.request.users.UpdateUserRequest;
import com.illia.admin.model.response.users.CreateUserResponse;
import com.illia.admin.model.response.users.GetAllUsersResponse;
import com.illia.admin.model.response.users.GetUserResponse;
import com.illia.admin.model.response.users.UpdateUserResponse;

public interface UserService {

    CreateUserResponse createUser(CreateUserRequest request);

    UpdateUserResponse updateUser(Long userId, UpdateUserRequest request);

    GetUserResponse getUserById(Long userId);

    GetAllUsersResponse getAllUsers();

    void deleteUser(Long userId);
}