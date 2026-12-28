package com.blossom.ecommerce.application.dto.request;

import java.math.BigDecimal;

public record ProductSearchRequest(
        String name,
        String category,
        BigDecimal minPrice,
        BigDecimal maxPrice
) {}
