package com.blossom.ecommerce.presentation.request;

import java.math.BigDecimal;

public record ProductSearchRequest(
        String name,
        Long categoryId,
        BigDecimal minPrice,
        BigDecimal maxPrice
) {}
