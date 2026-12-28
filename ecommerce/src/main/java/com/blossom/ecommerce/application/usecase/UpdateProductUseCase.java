package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.request.CreateProductRequest;
import com.blossom.ecommerce.application.dto.request.UpdateProductRequest;
import com.blossom.ecommerce.application.dto.response.ProductResponse;

public interface UpdateProductUseCase {
    ProductResponse execute(
            Long id,
            UpdateProductRequest request
    );
}
