package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.response.ProductResponse;
import com.blossom.ecommerce.application.usecase.GetProductUseCase;
import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.domain.repository.ProductRepository;
import com.blossom.ecommerce.presentation.request.ProductSearchRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetProductService implements GetProductUseCase {

    private final ProductRepository productRepository;

    public GetProductService(
            ProductRepository productRepository
    ){
        this.productRepository = productRepository;
    }

    @Override
    public List<ProductResponse> execute(
            ProductSearchRequest request
    ){

        return productRepository.search(
                        request.name(),
                        request.categoryId(),
                        request.minPrice(),
                        request.maxPrice()
                )
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ProductResponse findById(
            Long id
    ){

        Product product =
                productRepository.findById(id)
                        .orElseThrow(
                                () ->
                                        new RuntimeException(
                                                "Product not found"
                                        )
                        );
        return toResponse(product);
    }

    private ProductResponse toResponse(
            Product product
    ){
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getCategory().getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                product.isActive()
        );
    }

}
