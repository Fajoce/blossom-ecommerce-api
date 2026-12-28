package com.blossom.ecommerce.infrastructure.persistence;

import com.blossom.ecommerce.infrastructure.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;


public interface SpringDataProductRepository
        extends JpaRepository<ProductEntity, Long> {


    List<ProductEntity> findByNameContainingIgnoreCase(
            String name
    );


    List<ProductEntity> findByCategoryId(
            Long categoryId
    );


    List<ProductEntity> findByPriceBetween(
            BigDecimal minPrice,
            BigDecimal maxPrice
    );


    List<ProductEntity>
    findByNameContainingIgnoreCaseAndCategoryIdAndPriceBetween(
            String name,
            Long categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice
    );

}