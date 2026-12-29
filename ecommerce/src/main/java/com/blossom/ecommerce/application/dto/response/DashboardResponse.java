package com.blossom.ecommerce.application.dto.response;

import java.math.BigDecimal;

public record DashboardResponse(
        long totalProducts,
        long outOfStock,
        long totalOrders,
        BigDecimal totalSales,
        long totalUsers
) {
}
