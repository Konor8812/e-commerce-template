package com.illia.auth.service;

import com.illia.auth.model.UserDTO;
import com.illia.auth.model.request.AddUserRequest;
import com.illia.inventory.model.request.UpdateUserRequest;

import java.util.List;

public interface AuthorizationService {

    UserDTO addUser(AddUserRequest request);

    UserDTO updateUser(Long userId, UpdateUserRequest request);

    UserDTO getUserById(Long userId);

    List<UserDTO> getAllUsers();

    void deleteUser(Long userId);
}