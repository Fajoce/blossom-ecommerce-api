package com.blossom.ecommerce.infrastructure.persistence;

import com.blossom.ecommerce.infrastructure.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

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

}
