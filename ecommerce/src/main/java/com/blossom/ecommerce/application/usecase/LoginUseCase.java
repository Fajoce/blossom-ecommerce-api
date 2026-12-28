package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.request.LoginRequest;
import com.blossom.ecommerce.application.dto.response.LoginResponse;

public interface LoginUseCase {
    LoginResponse execute(LoginRequest request);

}
