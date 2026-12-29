package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.domain.model.Order;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetRecentOrdersUseCase {
    private final OrderRepository repository;
    public GetRecentOrdersUseCase(
            OrderRepository repository
    ){

        this.repository = repository;

    }

    public List<Order> execute(){

        return repository.findRecentOrders();

    }

}
