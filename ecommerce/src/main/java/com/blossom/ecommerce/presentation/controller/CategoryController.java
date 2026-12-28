package com.blossom.ecommerce.presentation.controller;

import com.blossom.ecommerce.application.dto.response.CategoryResponse;
import org.springframework.web.bind.annotation.GetMapping;
import com.blossom.ecommerce.application.usecase.GetCategoriesUseCase;


import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final GetCategoriesUseCase getCategoriesUseCase;
    public CategoryController(
            GetCategoriesUseCase getCategoriesUseCase
    ){

        this.getCategoriesUseCase =
                getCategoriesUseCase;

    }
    @GetMapping
    public List<CategoryResponse> getCategories(){
        return getCategoriesUseCase.execute();
    }
}
