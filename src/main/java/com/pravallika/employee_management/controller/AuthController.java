package com.pravallika.employee_management.controller;

import com.pravallika.employee_management.User;
import com.pravallika.employee_management.dto.LoginRequest;
import com.pravallika.employee_management.dto.LoginResponse;
import com.pravallika.employee_management.dto.RegisterUserRequest;
import com.pravallika.employee_management.service.JwtService;
import com.pravallika.employee_management.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
public class AuthController {
    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }
    @PostMapping("/auth/register")
    public Map<String, String> create(
            @Valid @RequestBody RegisterUserRequest request) {

        userService.registerUser(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );

        return Map.of("message", "User registered successfully");
    }

    @PostMapping("/auth/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        User user = userService.authenticate(
                request.getUsername(),
                request.getPassword()
        );

        String token = jwtService.generateToken(user);

        return new LoginResponse(token, "Bearer");
    }
}
