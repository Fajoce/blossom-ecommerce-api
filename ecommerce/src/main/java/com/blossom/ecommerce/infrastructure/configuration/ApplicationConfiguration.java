package com.blossom.ecommerce.infrastructure.configuration;

import com.blossom.ecommerce.application.service.CreateProductService;
import com.blossom.ecommerce.application.usecase.CreateProductUseCase;
import com.blossom.ecommerce.application.mapper.ProductMapper;
import com.blossom.ecommerce.domain.repository.CategoryRepository;
import com.blossom.ecommerce.domain.repository.ProductRepository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {


    @Bean
    public CreateProductUseCase createProductUseCase(
            ProductRepository productRepository,
            CategoryRepository categoryRepository,
            ProductMapper mapper
    ){

        return new CreateProductService(
                productRepository,
                categoryRepository,
                mapper
        );
    }

}
