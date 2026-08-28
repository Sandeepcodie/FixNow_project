package com.fixnow.FixNow.Identity.service.imp1;

import com.fixnow.FixNow.Identity.dto.UserCreateRequest;
import com.fixnow.FixNow.Identity.dto.UserResponse;
import com.fixnow.FixNow.Identity.dto.UserUpdateRequest;
import com.fixnow.FixNow.Identity.entity.User;
import com.fixnow.FixNow.Identity.enums.UserStatus;
import com.fixnow.FixNow.Identity.mapper.UserMapper;
import com.fixnow.FixNow.Identity.repository.UserRepository;
import com.fixnow.FixNow.Identity.service.UserService;
import com.fixnow.FixNow.common.exception.DuplicateEmailException;
import com.fixnow.FixNow.common.exception.DuplicatePhoneException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.fixnow.FixNow.common.exception.UserNotFoundException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse createUser(UserCreateRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("Email already registered");
        }
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new DuplicatePhoneException("Phone already registered");
        }

        User user = UserMapper.toEntity(request);

        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );

        User savedUser = userRepository.save(user);

        return UserMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with id: " + id)
                );

        return UserMapper.toResponse(user);
    }

    @Override
    public UserResponse updateUser(Long id, UserUpdateRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id
                        )
                );

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        user.setUpdatedAt(LocalDateTime.now());

        User updatedUser = userRepository.save(user);

        return UserMapper.toResponse(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id
                        )
                );

        user.setStatus(UserStatus.INACTIVE);

        userRepository.save(user);
    }
}