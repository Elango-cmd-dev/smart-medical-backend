package com.elan.medical_application.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.elan.medical_application.dto.UserRequest;
import com.elan.medical_application.dto.UserResponse;
import com.elan.medical_application.service.UserService;
import com.elan.medical_application.util.JwtUtils;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    // ✅ 1. Get currently logged-in user profile
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getProfile(@RequestHeader("Authorization") String token) {
        String email = jwtUtils.getEmailFromToken(token);
        return ResponseEntity.ok(userService.getUserProfile(email));
    }

    // ✅ 2. Update current user's profile
    @PutMapping("/me")
    public ResponseEntity<UserResponse> updateProfile(@RequestHeader("Authorization") String token,
                                                      @RequestBody UserRequest request) {
        String email = jwtUtils.getEmailFromToken(token);
        return ResponseEntity.ok(userService.updateUserProfile(email, request));
    }

    // ✅ 3. Get all users (Admin Only)
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // ✅ 4. Get user by ID (Admin Only)
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // ✅ 5. Deactivate / Reactivate user (Admin)
    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateUserStatus(@PathVariable Long id, @RequestParam Boolean isActive) {
        String message = userService.updateUserStatus(id, isActive);
        return ResponseEntity.ok(message);
    }

    // ✅ 6. Delete user (Admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        String message = userService.deleteUser(id);
        return ResponseEntity.ok(message);
    }
}
