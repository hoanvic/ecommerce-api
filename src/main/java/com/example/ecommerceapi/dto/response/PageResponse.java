package com.example.ecommerceapi.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.domain.Page;

import java.util.List;

public record PageResponse<T>(
        @JsonProperty("items")
        List<T> items,

        @JsonProperty("page")
        int page,

        @JsonProperty("size")
        int size,

        @JsonProperty("total_elements")
        long totalElements,

        @JsonProperty("total_pages")
        int totalPages
) {
    /**
     * Method biến đổi từ Spring Data Page<T> chuẩn
     */
    public static <T> PageResponse<T> of(Page<T> page) {

        return of(page, page.getContent());
    }

    /**
     * Method hỗ trợ map Entity sang DTO trực tiếp
     */
    public static <T, R> PageResponse<R> of(Page<T> page, List<R> mappedItems) {
        return new PageResponse<>(
                mappedItems,
                page.getNumber() + 1,
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }
}
