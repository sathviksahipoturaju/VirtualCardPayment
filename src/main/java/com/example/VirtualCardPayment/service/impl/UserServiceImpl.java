package com.example.VirtualCardPayment.service.impl;

import com.example.VirtualCardPayment.dto.request.LoginRequest;
import com.example.VirtualCardPayment.dto.request.RegisterUserRequest;
import com.example.VirtualCardPayment.dto.response.AuthResponse;
import com.example.VirtualCardPayment.dto.response.UserResponse;
import com.example.VirtualCardPayment.entity.Users;
import com.example.VirtualCardPayment.mapper.UserMapper;
import com.example.VirtualCardPayment.repository.UserRepository;
import com.example.VirtualCardPayment.security.util.JwtUtil;
import com.example.VirtualCardPayment.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse registerUser(RegisterUserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        Users user = UserMapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        Users savedUser = userRepository.save(user);

        return UserMapper.toResponse(savedUser);
    }

    @Override
    public AuthResponse authenticateUser(LoginRequest request) {

        Users user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = JwtUtil.generateToken(
                user.getId(),
                user.getEmail()
        );

        return new AuthResponse(
                token,
                "Bearer",
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}
