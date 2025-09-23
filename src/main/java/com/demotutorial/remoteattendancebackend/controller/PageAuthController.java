package com.demotutorial.remoteattendancebackend.controller;

import com.demotutorial.remoteattendancebackend.dto.AuthResponse;
import com.demotutorial.remoteattendancebackend.dto.LoginRequest;
import com.demotutorial.remoteattendancebackend.dto.RegisterRequest;
import com.demotutorial.remoteattendancebackend.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class PageAuthController {

    private final UserService userService;

    public PageAuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role,
            HttpServletResponse response
    ) {
        AuthResponse authResponse = userService.register(new RegisterRequest(username, password, role));

        Cookie cookie = new Cookie("jwt", authResponse.getToken());
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        response.addCookie(cookie);

        return "redirect:/login";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String username,
            @RequestParam String password,
            HttpServletResponse response
    ) {
        try {
            AuthResponse authResponse = userService.login(new LoginRequest(username, password));

        Cookie cookie = new Cookie("jwt", authResponse.getToken());
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        response.addCookie(cookie);

        String role = userService.getRoleByUsername(username);

        // Redirect dynamically
        if (role.equals("ROLE_ADMIN")) {
            return "redirect:/admin/home";
        } else {
            return "redirect:/user/home";
        }
    }
        catch (RuntimeException e) {
            return "redirect:/login?error=" + e.getMessage();
        }
    }
}
