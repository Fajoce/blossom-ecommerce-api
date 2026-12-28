package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.request.CreateOrderRequest;
import com.blossom.ecommerce.application.dto.response.OrderResponse;

public interface CreateOrderUseCase {
    OrderResponse execute(
            CreateOrderRequest request
    );
}
