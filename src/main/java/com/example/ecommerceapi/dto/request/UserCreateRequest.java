package com.example.ecommerceapi.dto.request;

import java.time.LocalDate;

public record UserCreateRequest(
        String username,
        String password,
        String firstName,
        String lastName,
        LocalDate dob
) {
}
