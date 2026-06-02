package com.elan.medical_application.service;

import java.util.List;

import com.elan.medical_application.dto.UserRequest;
import com.elan.medical_application.dto.UserResponse;

public interface UserService {
    UserResponse getUserProfile(String email);
    UserResponse updateUserProfile(String email, UserRequest request);
    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    String updateUserStatus(Long id, Boolean isActive);
    String deleteUser(Long id);
}
