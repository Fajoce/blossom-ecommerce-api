package com.blossom.ecommerce.application.dto.response;

import com.blossom.ecommerce.domain.enums.Category;
import java.math.BigDecimal;

public record ProductResponse(

        Long id,
        String name,
        String description,
        Long categoryId,
        String categoryName,
        BigDecimal price,
        Integer stock,
        boolean active
){}


