package com.illia.admin.service.impl;

import com.illia.admin.data.UserProfileRepository;
import com.illia.admin.model.request.users.CreateUserRequest;
import com.illia.admin.model.request.users.UpdateUserRequest;
import com.illia.admin.model.response.users.CreateUserResponse;
import com.illia.admin.model.response.users.GetAllUsersResponse;
import com.illia.admin.model.response.users.GetUserResponse;
import com.illia.admin.model.response.users.UpdateUserResponse;
import com.illia.admin.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserProfileRepository userProfileRepository;

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {
        return null;
    }

    @Override
    public UpdateUserResponse updateUser(Long userId, UpdateUserRequest request) {
        return null;
    }

    @Override
    public GetUserResponse getUserById(Long userId) {
        return null;
    }

    @Override
    public GetAllUsersResponse getAllUsers() {
        return null;
    }

    @Override
    public void deleteUser(Long userId) {

    }
}