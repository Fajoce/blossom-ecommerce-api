package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.response.DashboardResponse;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import com.blossom.ecommerce.domain.repository.ProductRepository;
import com.blossom.ecommerce.domain.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class GetDashboardUseCase {


    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;


    public GetDashboardUseCase(
            ProductRepository productRepository,
            OrderRepository orderRepository,
            UserRepository userRepository
    ){

        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;

    }


    public DashboardResponse execute(){


        return new DashboardResponse(

                productRepository.count(),

                productRepository.countByStockLessThanEqual(0),

                orderRepository.count(),

                orderRepository.sumTotalSales()
                        .orElse(BigDecimal.ZERO),

                userRepository.count()

        );

    }
}