package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.response.CategoryResponse;

import java.util.List;

public interface GetCategoriesUseCase {
    List<CategoryResponse> execute();
}
