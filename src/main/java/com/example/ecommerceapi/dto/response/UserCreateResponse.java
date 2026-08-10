package com.example.ecommerceapi.dto.response;

import java.time.LocalDate;

public record UserCreateResponse(
        String id,
        String username,
        String password,
        String firstName,
        String lastName,
        LocalDate dob
) {
}
