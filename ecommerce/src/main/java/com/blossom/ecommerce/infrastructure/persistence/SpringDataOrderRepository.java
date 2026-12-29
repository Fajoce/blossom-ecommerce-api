package com.blossom.ecommerce.infrastructure.persistence;

import com.blossom.ecommerce.infrastructure.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface SpringDataOrderRepository
        extends JpaRepository<OrderEntity, Long> {

    List<OrderEntity> findByUserId(Long userId);
    @Query("""
       select o 
       from OrderEntity o
       left join fetch o.items
       left join fetch o.user
       where o.user.id = :userId
       """)
    List<OrderEntity> findByUserIdWithItems(
            @Param("userId") Long userId
    );
    @Query("""
    SELECT SUM(i.unitPrice * i.quantity)
    FROM OrderItemEntity i
""")
    Optional<BigDecimal> sumTotalSales();

    List<OrderEntity> findTop5ByOrderByCreatedAtDesc();

    @Query(value = """
    SELECT 
        EXTRACT(MONTH FROM created_at) AS month,
        SUM(total_amount) AS sales
    FROM orders
    GROUP BY EXTRACT(MONTH FROM created_at)
    ORDER BY EXTRACT(MONTH FROM created_at)
    """,
            nativeQuery = true)
    List<Object[]> findSalesByMonth();
}
