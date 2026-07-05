package com.example.VirtualCardPayment.mapper;

import com.example.VirtualCardPayment.dto.request.RegisterUserRequest;
import com.example.VirtualCardPayment.dto.response.UserResponse;
import com.example.VirtualCardPayment.entity.Users;

public class UserMapper {

    public static Users toEntity(RegisterUserRequest request) {
        if (request == null) return null;

        Users user = new Users();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return user;
    }

    public static UserResponse toResponse(Users user) {
        if (user == null) return null;

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }
}
