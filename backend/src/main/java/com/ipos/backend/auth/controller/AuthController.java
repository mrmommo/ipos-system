package com.ipos.backend.auth.controller;

import com.ipos.backend.auth.dto.AuthMeResponse;
import com.ipos.backend.auth.dto.LoginRequest;
import com.ipos.backend.auth.dto.LoginResponse;
import com.ipos.backend.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }

    @GetMapping("/me")
    public AuthMeResponse me(
            Authentication authentication) {

        return authService.me(
                authentication.getName()
        );
    }

    @GetMapping("/debug")
    public Map<String, Object> debug(
            Authentication authentication) {

        return Map.of(
                "username",
                authentication.getName(),

                "authorities",
                authentication.getAuthorities()
        );
    }
}