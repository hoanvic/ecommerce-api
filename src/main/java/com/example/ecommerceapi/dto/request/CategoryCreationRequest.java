package com.example.ecommerceapi.dto.request;

public record CategoryCreationRequest(
        String categoryName,
        String description,
        String slug,
        Integer sortOrder,
        boolean isActive
) {
}
