package com.elan.medical_application.model;

import java.time.LocalDateTime;
import com.elan.medical_application.enums.RoleType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder
@Table(name = "users")
public class User {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private String email;

    private String passwordHash;

    private String phone;

    @Enumerated(EnumType.STRING)
    private RoleType role;
    
    private String address;

    private Boolean isActive;
    
    private Boolean emailVerified;
    
    private String otpCode;
    
    private LocalDateTime otpExpiry;

    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}

