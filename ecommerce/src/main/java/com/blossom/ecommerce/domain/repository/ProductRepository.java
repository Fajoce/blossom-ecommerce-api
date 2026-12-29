package com.blossom.ecommerce.domain.repository;

import com.blossom.ecommerce.domain.model.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {


    Product save(Product product);


    Optional<Product> findById(Long id);


    List<Product> findAll();


    List<Product> findByNameContaining(
            String name
    );


    List<Product> findByCategory(
            Long categoryId
    );


    List<Product> findByPriceBetween(
            BigDecimal minPrice,
            BigDecimal maxPrice
    );


    List<Product> search(
            String name,
            Long categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice
    );

    void delete(Product product);
    boolean decreaseStock(
            Long id,
            Integer quantity
    );

    long count();

    long countByStockLessThanEqual(Integer stock);

}

