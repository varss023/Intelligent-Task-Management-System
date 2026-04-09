package com.taskmanagement.backend.controller;

import com.taskmanagement.backend.dto.LoginRequestDto;
import com.taskmanagement.backend.dto.RegisterDto;
import com.taskmanagement.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterDto dto) {
        authService.register(dto);
        return "Registered successfully";
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequestDto dto) {
        return authService.login(dto);
    }

    @PostMapping("/logout")
    public String logout() {
        authService.logout();
        return "Logged out successfully";
    }
}