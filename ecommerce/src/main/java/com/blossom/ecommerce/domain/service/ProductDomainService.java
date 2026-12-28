package com.blossom.ecommerce.domain.service;

import com.blossom.ecommerce.domain.exception.DomainException;
import com.blossom.ecommerce.domain.model.Product;

public class ProductDomainService {
    public void validateAvailability(
            Product product,
            Integer quantity
    ){
        if(product.getStock() < quantity){
            throw new DomainException(
                    "Product does not have enough stock"
            );
        }
    }
}
