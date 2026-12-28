package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.request.CreateProductRequest;
import com.blossom.ecommerce.application.dto.response.ProductResponse;
import com.blossom.ecommerce.application.mapper.ProductMapper;
import com.blossom.ecommerce.application.usecase.CreateProductUseCase;
import com.blossom.ecommerce.domain.model.Category;
import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.domain.repository.CategoryRepository;
import com.blossom.ecommerce.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateProductService implements CreateProductUseCase {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;


    public CreateProductService(
            ProductRepository productRepository,
            CategoryRepository categoryRepository,
            ProductMapper mapper
    ){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }


    @Override
    public ProductResponse execute(
            CreateProductRequest request
    ){

        Category category =
                categoryRepository
                        .findById(request.categoryId())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Category not found"
                                )
                        );


        Product product =
                new Product(
                        null,
                        request.name(),
                        request.description(),
                        category,
                        request.price(),
                        request.stock()
                );


        Product saved =
                productRepository.save(product);


        return mapper.toResponse(saved);
    }
}