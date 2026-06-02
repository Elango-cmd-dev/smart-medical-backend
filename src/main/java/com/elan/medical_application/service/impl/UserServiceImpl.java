package com.elan.medical_application.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.elan.medical_application.dto.UserRequest;
import com.elan.medical_application.dto.UserResponse;
import com.elan.medical_application.model.User;
import com.elan.medical_application.repository.UserRepository;
import com.elan.medical_application.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // ✅ 1. Get logged-in user profile
    @Override
    public UserResponse getUserProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToResponse(user);
    }

    // ✅ 2. Update own profile
    @Override
    public UserResponse updateUserProfile(String email, UserRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());

        userRepository.save(user);
        return mapToResponse(user);
    }

    // ✅ 3. List all users (Admin)
    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ 4. Get user by ID (Admin)
    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToResponse(user);
    }

    // ✅ 5. Activate / Deactivate user (Admin)
    @Override
    public String updateUserStatus(Long id, Boolean isActive) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            return "User not found";
        }
        User user = optionalUser.get();
        user.setIsActive(isActive);
        userRepository.save(user);
        return isActive ? "User activated successfully" : "User deactivated successfully";
    }

    // ✅ 6. Delete user (Admin)
    @Override
    public String deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            return "User not found";
        }
        userRepository.deleteById(id);
        return "User deleted successfully";
    }

    // 🧩 Helper to convert Entity → DTO
    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .address(user.getAddress())
                .role(user.getRole())
                .isActive(user.getIsActive())
                .emailVerified(user.getEmailVerified())
                .build();
    }
}
