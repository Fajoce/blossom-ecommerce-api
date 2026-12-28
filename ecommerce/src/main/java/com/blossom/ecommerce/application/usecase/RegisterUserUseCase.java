package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.request.RegisterRequest;
import com.blossom.ecommerce.application.dto.response.UserResponse;

public interface RegisterUserUseCase {
    UserResponse execute(RegisterRequest request);

}
