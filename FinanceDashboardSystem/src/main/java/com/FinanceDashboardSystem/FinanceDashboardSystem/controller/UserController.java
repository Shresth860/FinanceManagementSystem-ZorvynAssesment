package com.FinanceDashboardSystem.FinanceDashboardSystem.controller;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user.CreateUserDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user.UpdateUserDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user.UserResponseDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.User;
import com.FinanceDashboardSystem.FinanceDashboardSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //  Create User (ADMIN only)
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody CreateUserDTO dto) {
        return ResponseEntity.status(201).body(userService.createUser(dto));
    }

    // Get Current User
    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getCurrentUser(Authentication auth) {
        return ResponseEntity.ok(userService.getCurrentUser(auth.getName()));
    }

    // Get All Users (ADMIN)
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    //  Update User (ADMIN)
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserDTO dto) {

        return ResponseEntity.ok(userService.updateUser(id, dto));
    }

    //  Delete/Deactivate User (ADMIN)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

 }
