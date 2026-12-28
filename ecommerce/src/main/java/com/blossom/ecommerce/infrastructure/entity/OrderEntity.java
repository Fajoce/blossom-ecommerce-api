package com.blossom.ecommerce.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;



@Entity
@Table(
        name = "orders"
)
@Getter
@Setter
@NoArgsConstructor
public class OrderEntity extends BaseEntity {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private UserEntity user;



    @Column(
            nullable = false,
            length = 30
    )
    private String status;



    @Column(
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal totalAmount;



    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<OrderItemEntity> items =
            new ArrayList<>();

    public void addItem(OrderItemEntity item){

        items.add(item);
        item.setOrder(this);

    }

}