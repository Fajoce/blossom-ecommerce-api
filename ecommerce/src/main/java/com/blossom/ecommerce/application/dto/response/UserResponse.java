package com.blossom.ecommerce.application.dto.response;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email
) {
}
