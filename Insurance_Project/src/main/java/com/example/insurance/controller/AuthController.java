package com.example.insurance.controller;

import com.example.insurance.dto.LoginRequest;
import com.example.insurance.dto.RegisterRequest;
import com.example.insurance.model.User;
import com.example.insurance.repository.UserRepository;
import com.example.insurance.security.JwtUtil;
import com.example.insurance.service.AuthService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public AuthController(AuthService authService,
                          AuthenticationManager authenticationManager,
                          JwtUtil jwtUtil,
                          UserRepository userRepository) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    // ✅ POLICYHOLDER REGISTRATION
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        authService.registerPolicyHolder(request);
        return "Policyholder registered successfully!";
    }

    // ✅ LOGIN - RETURNS JWT TOKEN
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return jwtUtil.generateToken(
                user.getUsername(),
                user.getRole().name()
        );
    }
}