package com.blossom.ecommerce.application.dto.request;

import com.blossom.ecommerce.domain.enums.Category;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;


public record CreateProductRequest(
        @NotBlank
        String name,
        String description,
        @NotNull
        Long categoryId,
        @NotNull
        BigDecimal price,
        @NotNull
        Integer stock
) {}

