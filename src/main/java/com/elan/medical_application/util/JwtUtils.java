package com.elan.medical_application.util;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import com.elan.medical_application.security.JwtTokenProvider;

@Component
@RequiredArgsConstructor
public class JwtUtils {

    private final JwtTokenProvider jwtTokenProvider;

    /**
     * Extract email (username) from Authorization header
     * @param bearerToken "Bearer <jwt>"
     * @return email from JWT token
     */
    public String getEmailFromToken(String bearerToken) {
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            String token = bearerToken.substring(7);
            return jwtTokenProvider.getUsernameFromJwt(token);
        }
        throw new IllegalArgumentException("Invalid Authorization header");
    }
}
