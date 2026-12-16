package com.example.spring_learning.controller;

import org.springframework.web.bind.annotation.*;

import com.example.spring_learning.dto.LoginRequest;
import com.example.spring_learning.dto.LoginResponse;
import com.example.spring_learning.service.AuthService;


@RestController 
@RequestMapping("/auth")
public class AuthController {
    
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
    
}
