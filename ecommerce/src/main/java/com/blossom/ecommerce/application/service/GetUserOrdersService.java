package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.response.OrderItemResponse;
import com.blossom.ecommerce.application.dto.response.OrderResponse;
import com.blossom.ecommerce.application.usecase.GetUserOrdersUseCase;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetUserOrdersService
        implements GetUserOrdersUseCase {
    private final OrderRepository orderRepository;

    public GetUserOrdersService(
            OrderRepository orderRepository
    ) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<OrderResponse> execute(
            Long userId
    ) {
        return orderRepository
                .findByUserId(userId)
                .stream()
                .map(order ->
                        new OrderResponse(
                                order.getId(),
                                order.getUser().getId(),
                                order.getUser().getFirstName(),
                                order.getUser().getEmail(),
                                order.getStatus(),
                                order.getTotalAmount(),

                                order.getItems()
                                        .stream()
                                        .map(item ->
                                                new OrderItemResponse(
                                                        item.getProduct().getId(),
                                                        item.getProduct().getName(),
                                                        item.getQuantity(),
                                                        item.getPrice(),
                                                        item.getSubtotal(),
                                                        null,
                                                        null
                                                )
                                        )
                                        .toList(),

                                null
                        )
                )
                .toList();
    }
}
