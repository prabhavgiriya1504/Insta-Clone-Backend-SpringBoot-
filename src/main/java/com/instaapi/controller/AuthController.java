package com.instaapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.instaapi.models.User;
import com.instaapi.request.LoginRequest;
import com.instaapi.response.AuthResponse;
import com.instaapi.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * USER SIGNUP
     */
    @PostMapping("/signup")
    public ResponseEntity<User> registerUser(@RequestBody User user) {

        // Password hashing
        
        User createdUser = authService.register(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    /**
     * USER LOGIN
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        String token = authService.login(
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok(token);
    }
}

