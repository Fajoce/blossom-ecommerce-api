package com.blossom.ecommerce.domain.model;

import com.blossom.ecommerce.domain.model.Category;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Product {
    private Long id;
    private String name;
    private String description;
    private Category category;
    private BigDecimal price;
    private Integer stock;
    private boolean active;


    public Product(
            Long id,
            String name,
            String description,
            Category category,
            BigDecimal price,
            Integer stock
    ){
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.active = true;
    }
    public void update(
            String name,
            String description,
            Category category,
            BigDecimal price,
            Integer stock
    ){

        this.name = name;
        this.description = description;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public void decreaseStock(
            Integer quantity
    ){

        if(quantity > stock){
            throw new IllegalArgumentException(
                    "Insufficient stock"
            );
        }
        this.stock -= quantity;
    }
}
