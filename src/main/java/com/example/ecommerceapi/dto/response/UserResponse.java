package com.example.ecommerceapi.dto.response;

import com.example.ecommerceapi.enums.UserStatus;

public record UserResponse(
        String email,
        String password,
        String fullName,
        String phoneNumber,
        UserStatus status
) {
}
