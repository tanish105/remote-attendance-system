package com.demotutorial.remoteattendancebackend.controller;

import com.demotutorial.remoteattendancebackend.dto.LoginRequest;
import com.demotutorial.remoteattendancebackend.dto.RegisterRequest;
import com.demotutorial.remoteattendancebackend.dto.AuthResponse;
import com.demotutorial.remoteattendancebackend.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")  // <-- All endpoints under /auth
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return userService.register(request);  // return DTO instead of raw String
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
}
