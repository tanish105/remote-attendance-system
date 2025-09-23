package com.demotutorial.remoteattendancebackend.controller;

import com.demotutorial.remoteattendancebackend.dto.LoginRequest;
import com.demotutorial.remoteattendancebackend.dto.RegisterRequest;
import com.demotutorial.remoteattendancebackend.dto.AuthResponse;
import com.demotutorial.remoteattendancebackend.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")   // API endpoints under /api/auth
public class AuthApiController {

    private final UserService userService;

    public AuthApiController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return userService.login(request); // returns JWT token
    }
}
