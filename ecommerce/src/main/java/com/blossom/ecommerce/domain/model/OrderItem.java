package com.blossom.ecommerce.domain.model;

import lombok.Getter;
import java.math.BigDecimal;

@Getter
public class OrderItem {
    private Product product;
    private Integer quantity;
    private BigDecimal price;

    public OrderItem(
            Product product,
            Integer quantity
    ){
        System.out.println("====== CREATE ORDER ITEM ======");
        System.out.println("PRODUCT: " +
                (product != null ? product.getId() : "NULL"));
        System.out.println("QUANTITY: " + quantity);
        if(quantity == null || quantity <= 0){
            throw new IllegalArgumentException(
                    "Order item quantity is required"
            );
        }

        this.product = product;
        this.quantity = quantity;
        this.price = product.getPrice();
    }
    public BigDecimal getSubtotal(){

        return price.multiply(
                BigDecimal.valueOf(quantity)
        );

    }
}