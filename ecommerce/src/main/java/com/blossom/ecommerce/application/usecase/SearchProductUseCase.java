package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.response.ProductResponse;

import java.math.BigDecimal;
import java.util.List;

public interface SearchProductUseCase {


    List<ProductResponse> searchByName(
            String name
    );


    List<ProductResponse> searchByCategory(
            String category
    );


    List<ProductResponse> searchByPriceRange(
            BigDecimal min,
            BigDecimal max
    );

}
