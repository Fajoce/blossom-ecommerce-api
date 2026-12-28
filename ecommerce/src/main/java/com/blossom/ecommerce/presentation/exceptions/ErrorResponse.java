package com.blossom.ecommerce.presentation.exceptions;

public record ErrorResponse(
        String code,
        String message
) {}
