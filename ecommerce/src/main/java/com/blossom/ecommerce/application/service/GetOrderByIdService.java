package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.response.OrderItemResponse;
import com.blossom.ecommerce.application.dto.response.OrderResponse;
import com.blossom.ecommerce.application.usecase.GetOrderByIdUseCase;

import com.blossom.ecommerce.domain.exception.ResourceNotFoundException;
import com.blossom.ecommerce.domain.model.Order;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class GetOrderByIdService
        implements GetOrderByIdUseCase {

    private final OrderRepository orderRepository;

    public GetOrderByIdService(
            OrderRepository orderRepository
    ) {

        this.orderRepository = orderRepository;

    }

    @Override
    public OrderResponse execute(
            Long orderId,
            Long userId
    ) {

        Order order = orderRepository
                .findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found"
                        ));

        if (!order.getUser().getId().equals(userId)) {

            throw new ResourceNotFoundException(
                    "Order not found"
            );

        }

        return new OrderResponse(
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
        );

    }

}