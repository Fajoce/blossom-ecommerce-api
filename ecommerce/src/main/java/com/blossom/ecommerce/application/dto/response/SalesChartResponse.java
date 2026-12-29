package com.blossom.ecommerce.application.dto.response;

import java.math.BigDecimal;

public record SalesChartResponse(

        String month,

        BigDecimal sales

) {}
