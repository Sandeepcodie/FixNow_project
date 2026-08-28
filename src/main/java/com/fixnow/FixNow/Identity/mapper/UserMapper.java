package com.fixnow.FixNow.Identity.mapper;

import com.fixnow.FixNow.Identity.dto.UserCreateRequest;
import com.fixnow.FixNow.Identity.dto.UserResponse;
import com.fixnow.FixNow.Identity.entity.User;
import com.fixnow.FixNow.Identity.enums.UserRole;
import com.fixnow.FixNow.Identity.enums.UserStatus;

public class UserMapper {

    public static User toEntity(UserCreateRequest request) {

        User user = new User(
                request.getName(),
                request.getEmail(),
                request.getPhone(),
                UserRole.valueOf(request.getRole().toUpperCase())
        );

        user.setStatus(UserStatus.ACTIVE);

        return user;
    }

    public static UserResponse toResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
        response.setStatus(user.getStatus());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());

        return response;
    }
}