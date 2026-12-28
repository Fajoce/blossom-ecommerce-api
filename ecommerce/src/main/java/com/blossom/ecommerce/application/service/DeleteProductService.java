package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.usecase.DeleteProductUseCase;
import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteProductService
        implements DeleteProductUseCase {


    private final ProductRepository productRepository;


    public DeleteProductService(
            ProductRepository productRepository
    ){
        this.productRepository = productRepository;
    }


    @Override
    public void execute(Long id){

        Product product =
                productRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Product not found"
                                )
                        );


        productRepository.delete(product);
    }

}
