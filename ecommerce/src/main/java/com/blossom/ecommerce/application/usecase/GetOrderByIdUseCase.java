package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.response.OrderResponse;

public interface GetOrderByIdUseCase {

    OrderResponse execute(
            Long orderId,
            Long userId
    );

}
