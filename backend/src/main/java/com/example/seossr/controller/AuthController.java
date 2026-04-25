package com.example.seossr.controller;

import com.example.seossr.dto.ApiResponse;
import com.example.seossr.dto.AuthDtos;
import com.example.seossr.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<AuthDtos.AuthResponse> register(@Valid @RequestBody AuthDtos.RegisterRequest request) {
        return ApiResponse.<AuthDtos.AuthResponse>builder().success(true).data(authService.register(request)).build();
    }

    @PostMapping("/login")
    public ApiResponse<AuthDtos.AuthResponse> login(@Valid @RequestBody AuthDtos.LoginRequest request) {
        return ApiResponse.<AuthDtos.AuthResponse>builder().success(true).data(authService.login(request)).build();
    }
}
