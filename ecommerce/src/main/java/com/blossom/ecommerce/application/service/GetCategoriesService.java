package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.response.CategoryResponse;
import com.blossom.ecommerce.application.usecase.GetCategoriesUseCase;
import com.blossom.ecommerce.infrastructure.repository.JpaCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetCategoriesService
        implements GetCategoriesUseCase {
    private final JpaCategoryRepository repository;

    public GetCategoriesService(
            JpaCategoryRepository repository
    ){
        this.repository = repository;
    }

    @Override
    public List<CategoryResponse> execute(){
        return repository.findAll()

                .stream()

                .map(category ->

                        new CategoryResponse(

                                category.getId(),

                                category.getName()

                        )

                )

                .toList();
    }
}
