package com.example.VirtualCardPayment.controller;

import com.example.VirtualCardPayment.dto.request.LoginRequest;
import com.example.VirtualCardPayment.dto.request.RegisterUserRequest;
import com.example.VirtualCardPayment.dto.response.AuthResponse;
import com.example.VirtualCardPayment.dto.response.UserResponse;
import com.example.VirtualCardPayment.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody RegisterUserRequest request) {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return userService.authenticateUser(request);
    }
}
