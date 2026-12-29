package com.blossom.ecommerce.infrastructure.persistence;

import com.blossom.ecommerce.infrastructure.entity.ProductEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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
    long countByStockLessThanEqual(Integer stock);

    List<ProductEntity>
    findByNameContainingIgnoreCaseAndCategoryIdAndPriceBetween(
            String name,
            Long categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice
    );

    @Transactional
    @Modifying
    @Query("""
        UPDATE ProductEntity p
           SET p.stock = p.stock - :quantity
         WHERE p.id = :id
           AND p.stock >= :quantity
    """)
    int decreaseStock(
            @Param("id") Long id,
            @Param("quantity") Integer quantity
    );

}