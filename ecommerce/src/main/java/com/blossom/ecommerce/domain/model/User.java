package com.blossom.ecommerce.domain.model;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Getter
@NoArgsConstructor
public class User extends BaseEntity {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;

    private List<Order> orders = new ArrayList<>();

    public User(
            Long id,
            String firstName,
            String lastName,
            String email,
            String password,
            String role
    ){

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public void addOrder(Order order){

        orders.add(order);

    }

}
