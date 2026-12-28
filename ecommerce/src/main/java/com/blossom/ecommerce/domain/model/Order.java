package com.blossom.ecommerce.domain.model;


import lombok.Getter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Getter
public class Order {

    private Long id;
    private User user;

    private List<OrderItem> items =
            new ArrayList<>();

    private BigDecimal totalAmount;
    private String status;

    public Order(
            User user,
            List<OrderItem> items
    ){
        this.user = user;
        this.items = items;
        this.status = "CREATED";


        this.totalAmount =
                items.stream()
                        .map(OrderItem::getSubtotal)
                        .reduce(
                                BigDecimal.ZERO,
                                BigDecimal::add
                        );
    }
    public Order(
            Long id,
            User user,
            List<OrderItem> items,
            BigDecimal totalAmount,
            String status
    ){

        this.id = id;
        this.user = user;
        this.items = items;
        this.totalAmount = totalAmount;
        this.status = status;

    }

}