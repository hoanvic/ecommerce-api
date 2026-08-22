package com.example.ecommerceapi.controller;

import com.example.ecommerceapi.common.ApiResponse;
import com.example.ecommerceapi.dto.request.UserCreationRequest;
import com.example.ecommerceapi.dto.response.PageResponse;
import com.example.ecommerceapi.dto.response.UserResponse;
import com.example.ecommerceapi.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping
    ApiResponse<PageResponse<UserResponse>> findAllUser(@RequestParam int page,
                                                        @RequestParam(defaultValue = "10") int size) {

        return ApiResponse.<PageResponse<UserResponse>>builder()
                .result(userService.findAllUser(page, size))
                .build();
    }
}
