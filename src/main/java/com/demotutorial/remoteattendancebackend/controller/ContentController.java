package com.demotutorial.remoteattendancebackend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ContentController {
    // LANDING PAGE (with Register form)
    @GetMapping("/")
    public String index() {
        return "index"; // templates/index.html
    }

    // Separate Login Page
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // templates/login.html
    }

    // After login success
    @GetMapping("/user/home")
    public String userHomePage() {
        return "user-home"; // templates/user-home.html
    }

    @GetMapping("/admin/home")
    public String adminHomePage() {
        return "admin-home"; // create templates/admin-home.html
    }
}
