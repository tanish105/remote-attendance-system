package com.demotutorial.remoteattendancebackend.controller;

import com.demotutorial.remoteattendancebackend.dto.LoginRequest;
import com.demotutorial.remoteattendancebackend.dto.RegisterRequest;
import com.demotutorial.remoteattendancebackend.dto.AuthResponse;
import com.demotutorial.remoteattendancebackend.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")  // <-- All endpoints under /auth
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role
    ) {
        userService.register(new RegisterRequest(username, password, role));
        return "user-home";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String username,
            @RequestParam String password
    ) {
        userService.login(new LoginRequest(username, password));
        return "user-home";
    }
}
