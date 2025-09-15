package com.demotutorial.remoteattendancebackend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ContentController {
    @GetMapping("/")
    public String handleWelcome(){
        return "index";
    }
    @GetMapping("/auth/login")
    public String loginPage() {
        return "login"; // custom login template
    }
    @GetMapping("/auth/register")
    public String registerPage() {
        return "login"; // custom login template
    }
    @GetMapping("/admin/dashboard")
    public String handleAdminHome(){
            return "admin-dashboard";
    }
    @GetMapping("/user/home")
    public String handleUserHome(){
        return "user-home";
    }
}
