package com.ipos.backend.auth.service;

import com.ipos.backend.auth.dto.CreateUserRequest;
import com.ipos.backend.auth.dto.UserResponse;
import com.ipos.backend.auth.entity.Role;
import com.ipos.backend.auth.entity.User;
import com.ipos.backend.auth.repository.RoleRepository;
import com.ipos.backend.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    public void createUser(
            CreateUserRequest request) {

        if (userRepository.existsByUsername(
                request.getUsername())) {

            throw new RuntimeException(
                    "Username already exists");
        }

        Role role = roleRepository
                .findByCode(
                        request.getRoleCode()
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Role not found"
                        ));

        User user = User.builder()
                .username(request.getUsername())
                .passwordHash(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .build();

        user.getRoles().add(role);

        userRepository.save(user);
    }

    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(UserResponse::from)
                .toList();
    }

    public UserResponse getUserById(Long id) {

        User user = userRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));

        return UserResponse.from(user);
    }

    public void deleteUser(Long id) {

        User user = userRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));

        if ("admin".equals(user.getUsername())) {
            throw new RuntimeException(
                    "Admin account cannot be deleted");
        }

        userRepository.delete(user);
    }


}