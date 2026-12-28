package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.response.ProductResponse;
import com.blossom.ecommerce.presentation.request.ProductSearchRequest;

import java.util.List;

public interface GetProductUseCase {
    List<ProductResponse> execute(
            ProductSearchRequest request
    );

    ProductResponse findById(
            Long id
    );
}
