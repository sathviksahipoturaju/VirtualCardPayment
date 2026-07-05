package com.example.VirtualCardPayment.service;

import com.example.VirtualCardPayment.dto.request.LoginRequest;
import com.example.VirtualCardPayment.dto.request.RegisterUserRequest;
import com.example.VirtualCardPayment.dto.response.AuthResponse;
import com.example.VirtualCardPayment.dto.response.UserResponse;

public interface UserService {

    UserResponse registerUser(RegisterUserRequest request);

    AuthResponse authenticateUser(LoginRequest request);
}
