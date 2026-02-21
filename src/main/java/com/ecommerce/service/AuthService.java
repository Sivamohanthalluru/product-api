package com.ecommerce.service;

import com.ecommerce.entity.RefreshToken;
import com.ecommerce.repository.RefreshTokenRepository;
import com.ecommerce.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtUtil jwtUtil;
    private final RefreshTokenRepository refreshTokenRepository;

    public String login(String username) {

        String role = "USER";

        if(username.equalsIgnoreCase("admin")){
            role = "ADMIN";
        }

        String accessToken = jwtUtil.generateToken(username, role);
        String refreshToken = jwtUtil.generateRefreshToken(username);

        RefreshToken tokenEntity = new RefreshToken();
        tokenEntity.setUsername(username);
        tokenEntity.setToken(refreshToken);
        tokenEntity.setExpiryDate(LocalDateTime.now().plusDays(7));

        refreshTokenRepository.save(tokenEntity);

        return accessToken + "|" + refreshToken;
    }

    
    
    
    
    public String refresh(String refreshToken) {

        RefreshToken token = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        if (token.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Refresh token expired");
        }

        // ⭐ Determine role again
        String role = "USER";
        if(token.getUsername().equalsIgnoreCase("admin")){
            role = "ADMIN";
        }

        // ⭐ Generate NEW access token
        return jwtUtil.generateToken(token.getUsername(), role);
    }
    
    
    
    
    
    
    
    
}