package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.request.UpdateProductRequest;
import com.blossom.ecommerce.application.dto.response.ProductResponse;
import com.blossom.ecommerce.application.mapper.ProductMapper;
import com.blossom.ecommerce.application.usecase.UpdateProductUseCase;
import com.blossom.ecommerce.domain.model.Category;
import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.domain.repository.CategoryRepository;
import com.blossom.ecommerce.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateProductService
        implements UpdateProductUseCase {


    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;


    public UpdateProductService(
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
            Long id,
            UpdateProductRequest request
    ){

        Product product =
                productRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Product not found"
                                )
                        );


        Category category =
                categoryRepository.findById(
                                request.categoryId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Category not found"
                                )
                        );


        product.update(
                request.name(),
                request.description(),
                category,
                request.price(),
                request.stock()
        );


        Product updated =
                productRepository.save(product);


        return mapper.toResponse(updated);
    }
}
