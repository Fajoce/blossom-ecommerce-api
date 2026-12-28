package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.response.ProductResponse;

public interface GetProductByIdUseCase {
    ProductResponse execute(Long id);
}
