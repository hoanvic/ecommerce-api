package com.example.ecommerceapi.service;

import com.example.ecommerceapi.dto.request.UserCreationRequest;
import com.example.ecommerceapi.dto.response.UserResponse;
import com.example.ecommerceapi.entity.User;
import com.example.ecommerceapi.mapper.UserMapper;
import com.example.ecommerceapi.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {
    UserRepository userRepository;
    UserMapper userMapper;

    public UserResponse create(UserCreationRequest request) {

        User user = userMapper.toUser(request);

        if (userRepository.existsByEmail(user.getEmail()))
            throw new RuntimeException("User with email already exists");

        return userMapper.toUserResponse(userRepository.save(user));
    }

}
