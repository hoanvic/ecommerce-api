package com.example.ecommerceapi.dto.response;

public record CategoryResponse(
        Long id,
        String categoryName,
        String description,
        String slug,
        Integer sortOrder,
        boolean isActive
) {
}
