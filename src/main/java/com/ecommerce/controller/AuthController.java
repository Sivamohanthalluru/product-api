package com.ecommerce.controller;

import com.ecommerce.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public String login(@RequestParam String username) {

        return authService.login(username);
    }

    @PostMapping("/refresh")
    public String refresh(@RequestParam String refreshToken) {

        return authService.refresh(refreshToken);
    }
}