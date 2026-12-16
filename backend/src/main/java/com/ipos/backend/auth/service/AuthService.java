package com.ipos.backend.auth.service;

import com.ipos.backend.auth.dto.AuthMeResponse;
import com.ipos.backend.auth.dto.LoginRequest;
import com.ipos.backend.auth.dto.LoginResponse;
import com.ipos.backend.auth.entity.Role;
import com.ipos.backend.auth.entity.User;
import com.ipos.backend.auth.repository.UserRepository;
import com.ipos.backend.auth.security.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final CustomUserDetailsService
            userDetailsService;

    private final JwtService jwtService;

    private final UserRepository userRepository;

    public LoginResponse login(
            LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(
                        request.getUsername());

        String token =
                jwtService.generateToken(
                        userDetails);

        return new LoginResponse(token);
    }

    public AuthMeResponse me(String username) {

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));

        return AuthMeResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .roles(
                        user.getRoles()
                                .stream()
                                .map(Role::getCode)
                                .toList()
                )
                .build();
    }
}
