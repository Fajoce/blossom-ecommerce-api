package com.blossom.ecommerce.infrastructure.security;

public record AuthenticatedUser(
        Long id,
        String email,
        String role
) {
}
