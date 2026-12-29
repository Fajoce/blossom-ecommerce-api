package com.blossom.ecommerce.domain.repository;

import com.blossom.ecommerce.domain.model.Order;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(Long id);
    List<Order> findByUserId(Long userId);
    long count();

    Optional<BigDecimal> sumTotalSales();
    List<Order> findRecentOrders();

    List<Object[]> getSalesByMonth();
}
