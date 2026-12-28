package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.request.CreateProductRequest;
import com.blossom.ecommerce.application.dto.response.ProductResponse;

public interface CreateProductUseCase {
    ProductResponse execute(
            CreateProductRequest request
    );

}
