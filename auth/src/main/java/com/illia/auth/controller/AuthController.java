package com.illia.auth.controller;

import com.illia.auth.model.UserDTO;
import com.illia.auth.model.request.AddUserRequest;
import com.illia.auth.service.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class AuthController {

    private final UsersService usersService;

    // CREATE
    @PostMapping
    public ResponseEntity<UserDTO> addUser(@PathVariable Long userId,
                                           @RequestBody AddUserRequest request) {
        return ResponseEntity.ok(usersService.addUser(request));
    }

    // UPDATE
    @PutMapping("/{userId}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long userId,
                                              @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(usersService.updateUser(userId, request));
    }

    // GET BY ID
    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long userId) {
        return ResponseEntity.ok(usersService.getUserById(userId));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(usersService.getAllUsers());
    }

    // DELETE
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
        usersService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}