package com.fixnow.FixNow.Identity.service;

import com.fixnow.FixNow.Identity.dto.UserCreateRequest;
import com.fixnow.FixNow.Identity.dto.UserResponse;
import com.fixnow.FixNow.Identity.dto.UserUpdateRequest;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserCreateRequest request);

    UserResponse getUserById(Long id);
    void deleteUser(Long id);
    List<UserResponse> getAllUsers();
    UserResponse updateUser(Long id, UserUpdateRequest request);
}