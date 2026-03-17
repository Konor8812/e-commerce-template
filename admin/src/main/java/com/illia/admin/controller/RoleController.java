package com.illia.admin.controller;

import com.illia.admin.model.request.roles.CreateRoleRequest;
import com.illia.admin.model.request.roles.UpdateRoleRequest;
import com.illia.admin.model.response.roles.CreateRoleResponse;
import com.illia.admin.model.response.roles.GetAllRolesResponse;
import com.illia.admin.model.response.roles.GetRoleResponse;
import com.illia.admin.model.response.roles.UpdateRoleResponse;
import com.illia.admin.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<CreateRoleResponse> createRole(@RequestHeader("X-User-Id") Long actorId,
                                                         @RequestBody CreateRoleRequest request) {
        return ResponseEntity.ok(roleService.createRole(actorId, request));
    }

    @PutMapping("/{roleId}")
    public ResponseEntity<UpdateRoleResponse> updateRole(@RequestHeader("X-User-Id") Long actorId,
                                                         @PathVariable Long roleId,
                                                         @RequestBody UpdateRoleRequest request) {
        return ResponseEntity.ok(roleService.updateRole(actorId, roleId, request));
    }

    @GetMapping("/{roleId}")
    public ResponseEntity<GetRoleResponse> getRole(@PathVariable Long roleId) {
        return ResponseEntity.ok(roleService.getRoleById(roleId));
    }

    @GetMapping
    public ResponseEntity<GetAllRolesResponse> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @DeleteMapping("/{roleId}")
    public ResponseEntity<Void> deleteRole(@RequestHeader("X-User-Id") Long actorId,
                                           @PathVariable Long roleId) {
        roleService.deleteRole(actorId, roleId);
        return ResponseEntity.noContent().build();
    }
}