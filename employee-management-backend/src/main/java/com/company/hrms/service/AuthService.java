package com.company.hrms.service;

import com.company.hrms.dto.LoginRequest;
import com.company.hrms.dto.LoginResponse;
import com.company.hrms.entity.Role;
import com.company.hrms.entity.User;
import com.company.hrms.repository.UserRepository;
import com.company.hrms.security.JwtService;

import jakarta.annotation.PostConstruct;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    @PostConstruct
    public void init() {
        createDefaultAdmin();
    }

    public LoginResponse login(LoginRequest request) {

        User user = userRepository
                .findByUsername(
                        request.getUsername())
                .orElseThrow(() -> new RuntimeException(
                        "Invalid username or password"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException(
                    "Invalid username or password");
        }

        String token = jwtService.generateToken(
                user.getUsername(),
                user.getRole().name());

        return LoginResponse.builder()
                .token(token)
                .username(user.getUsername())
                .role(user.getRole().name())
                .message("Login successful")
                .build();
    }

    private void createDefaultAdmin() {

        if (userRepository.existsByUsername("admin")) {
            return;
        }

        User admin = User.builder()
                .username("admin")
                .password(
                        passwordEncoder.encode(
                                "admin123"))
                .role(Role.ADMIN)
                .build();

        userRepository.save(admin);
    }
}