package com.example.ecommerceapi.service;

import com.example.ecommerceapi.dto.request.UserCreationRequest;
import com.example.ecommerceapi.dto.response.PageResponse;
import com.example.ecommerceapi.dto.response.UserResponse;
import com.example.ecommerceapi.entity.User;
import com.example.ecommerceapi.mapper.UserMapper;
import com.example.ecommerceapi.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public PageResponse<UserResponse> findAllUser(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<User> pageUsers = userRepository.findAll(pageable);

        List<UserResponse> lstUserResponse = pageUsers.map(userMapper::toUserResponse).toList();

        return PageResponse.of(pageUsers, lstUserResponse);
    }
}
