package com.example.petadoption.controller;

import com.example.petadoption.payload.SignupRequest;
import com.example.petadoption.payload.LoginRequest;
import com.example.petadoption.payload.UserResponse;
import com.example.petadoption.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Signup endpoint
    @PostMapping("/signup")
    public ResponseEntity<UserResponse> signup(@RequestBody SignupRequest signupRequest) {
        UserResponse userResponse = userService.signup(signupRequest);
        return ResponseEntity.ok(userResponse);
    }

    // Login endpoint
    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@RequestBody LoginRequest loginRequest) {
        UserResponse userResponse = userService.login(loginRequest);
        return ResponseEntity.ok(userResponse);
    }
}
