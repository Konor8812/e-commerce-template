package com.illia.admin.controller;

import com.illia.admin.model.response.GetUsersByRoleResponse;
import com.illia.admin.model.request.AssignRoleRequest;
import com.illia.admin.model.request.RevokeRoleRequest;
import com.illia.admin.service.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/user-roles")
@RequiredArgsConstructor
public class UserRoleController {

    private final UserRoleService userRoleService;

    @GetMapping
    public ResponseEntity<GetUsersByRoleResponse> getUsersByRole(@PathVariable Long roleId) {
        return ResponseEntity.ok(userRoleService.getUsersByRole(roleId));
    }

    @PostMapping
    public ResponseEntity<Void> assignRole(@RequestHeader("X-User-Id") Long actorId,
                                           @RequestBody AssignRoleRequest request) {
        userRoleService.assignRole(actorId, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> revokeRole(@RequestHeader("X-User-Id") Long actorId,
                                           @RequestBody RevokeRoleRequest request) {
        userRoleService.revokeRole(actorId, request);
        return ResponseEntity.noContent().build();
    }

}