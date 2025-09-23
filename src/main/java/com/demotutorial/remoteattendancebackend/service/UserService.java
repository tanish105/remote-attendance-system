package com.demotutorial.remoteattendancebackend.service;

import com.demotutorial.remoteattendancebackend.dto.LoginRequest;
import com.demotutorial.remoteattendancebackend.dto.RegisterRequest;
import com.demotutorial.remoteattendancebackend.dto.AuthResponse;
import com.demotutorial.remoteattendancebackend.model.User;
import com.demotutorial.remoteattendancebackend.repository.UserRepository;
import com.demotutorial.remoteattendancebackend.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AuthResponse register(RegisterRequest request) {
        // hash password
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // prepend ROLE_ if not present
        String role = request.getRole().toUpperCase().startsWith("ROLE_")
                ? request.getRole().toUpperCase()
                : "ROLE_" + request.getRole().toUpperCase();

        // create and save user
        User user = new User(request.getUsername(), encodedPassword, role);
        userRepository.save(user);

        // generate token after registration
        String token = JwtUtil.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = JwtUtil.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token);
    }

    public String getRoleByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getRole();
    }
}
