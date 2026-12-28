package com.blossom.ecommerce.application.dto.request;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;


public record UpdateProductRequest(

        String name,

        String description,

        @NotNull
        Long categoryId,

        @NotNull
        BigDecimal price,

        @NotNull
        Integer stock

) {
}
