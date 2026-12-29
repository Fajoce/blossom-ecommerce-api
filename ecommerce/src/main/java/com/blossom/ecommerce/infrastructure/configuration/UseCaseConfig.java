package com.blossom.ecommerce.infrastructure.configuration;

import com.blossom.ecommerce.application.usecase.GetSalesChartUseCase;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class UseCaseConfig {


    @Bean
    public GetSalesChartUseCase getSalesChartUseCase(
            OrderRepository orderRepository
    ){

        return new GetSalesChartUseCase(
                orderRepository
        );

    }

}
