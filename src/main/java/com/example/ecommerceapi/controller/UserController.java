package com.example.ecommerceapi.controller;

import com.example.ecommerceapi.common.ApiResponse;
import com.example.ecommerceapi.dto.request.UserCreationRequest;
import com.example.ecommerceapi.dto.response.UserResponse;
import com.example.ecommerceapi.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/users")
public class UserController {
    UserService userService;

    @PostMapping("/create")
    ApiResponse<UserResponse> createUser(@RequestBody UserCreationRequest request) {

        return ApiResponse.<UserResponse>builder()
                .result(userService.create(request))
                .build();
    }
}
