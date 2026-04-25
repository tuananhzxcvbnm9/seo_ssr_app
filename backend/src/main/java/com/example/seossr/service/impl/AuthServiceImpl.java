package com.example.seossr.service.impl;

import com.example.seossr.dto.AuthDtos;
import com.example.seossr.entity.RoleName;
import com.example.seossr.entity.User;
import com.example.seossr.repository.RoleRepository;
import com.example.seossr.repository.UserRepository;
import com.example.seossr.security.JwtService;
import com.example.seossr.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) throw new IllegalArgumentException("Email already exists");
        if (userRepository.existsByUsername(request.username())) throw new IllegalArgumentException("Username already exists");

        var userRole = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseThrow(() -> new IllegalStateException("Default role not found"));

        User user = User.builder()
                .email(request.email())
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .enabled(true)
                .roles(Set.of(userRole))
                .build();
        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());
        return new AuthDtos.AuthResponse(token, "Bearer", user.getUsername(), user.getEmail());
    }

    @Override
    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        var user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        String token = jwtService.generateToken(user.getEmail());
        return new AuthDtos.AuthResponse(token, "Bearer", user.getUsername(), user.getEmail());
    }
}
