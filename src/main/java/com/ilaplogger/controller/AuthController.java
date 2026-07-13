package com.ilaplogger.controller;

import com.ilaplogger.dto.AuthResponse;
import com.ilaplogger.dto.LoginRequest;
import com.ilaplogger.dto.RegisterRequest;
import com.ilaplogger.dto.UserDTO;
import com.ilaplogger.model.User;
import com.ilaplogger.repo.UserRepository;
import com.ilaplogger.service.AuthService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;


    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request){
        return authService.register(request);
    }
    @GetMapping("/me")
    public UserDTO me(@AuthenticationPrincipal UserDetails userDetails) {
        return authService.getCurrentUser(userDetails.getUsername());
    }
}
