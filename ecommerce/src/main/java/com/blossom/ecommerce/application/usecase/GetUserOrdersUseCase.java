package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.response.OrderResponse;

import java.util.List;

public interface GetUserOrdersUseCase {
    List<OrderResponse> execute(
            Long userId
    );
}
