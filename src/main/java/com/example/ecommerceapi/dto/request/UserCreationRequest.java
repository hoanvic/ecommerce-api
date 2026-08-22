package com.example.ecommerceapi.dto.request;

import com.example.ecommerceapi.enums.UserStatus;

public record UserCreationRequest(
        String email,
        String password,
        String fullName,
        String phoneNumber,
        UserStatus status
) {
}
