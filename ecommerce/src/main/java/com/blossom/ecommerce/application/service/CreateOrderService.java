package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.request.CreateOrderRequest;
import com.blossom.ecommerce.application.dto.request.OrderItemRequest;
import com.blossom.ecommerce.application.dto.response.OrderItemResponse;
import com.blossom.ecommerce.application.dto.response.OrderResponse;
import com.blossom.ecommerce.application.usecase.CreateOrderUseCase;
import com.blossom.ecommerce.domain.exception.InsufficientStockException;
import com.blossom.ecommerce.domain.model.Order;
import com.blossom.ecommerce.domain.model.OrderItem;
import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.domain.model.User;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import com.blossom.ecommerce.domain.repository.ProductRepository;
import com.blossom.ecommerce.domain.repository.UserRepository;
import com.blossom.ecommerce.infrastructure.security.AuthenticatedUser;
import com.blossom.ecommerce.application.security.CurrentUserService;
import jakarta.transaction.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CreateOrderService implements CreateOrderUseCase {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;

    public CreateOrderService(
            OrderRepository orderRepository,
            ProductRepository productRepository,
            UserRepository userRepository, CurrentUserService currentUserService
    ){

        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;

        this.currentUserService = currentUserService;
    }

    @Override
    @Transactional
    public OrderResponse execute(
            CreateOrderRequest request
    ){

        Long userId =
                currentUserService.getCurrentUserId();


        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );

        List<OrderItem> items =
                request.items()
                        .stream()
                        .map(this::createItem)
                        .toList();
        Order order =
                new Order(
                        user,
                        items
                );

        Order saved =
                orderRepository.save(order);

        return new OrderResponse(
                saved.getId(),
                saved.getUser().getId(),
                saved.getUser().getFirstName()
                        + " "
                        + saved.getUser().getLastName(),
                saved.getUser().getEmail(),
                saved.getStatus(),
                saved.getTotalAmount(),

                saved.getItems()
                        .stream()
                        .map(item -> new OrderItemResponse(
                                item.getProduct().getId(),
                                item.getProduct().getName(),
                                item.getQuantity(),
                                item.getProduct().getPrice(),
                                item.getSubtotal(),
                                null,
                                null
                        ))
                        .toList(),

                LocalDateTime.now()
        );
    }
    private OrderItem createItem(
            OrderItemRequest request
    ){
        if(request.quantity() == null || request.quantity() <= 0){

            throw new RuntimeException(
                    "Quantity must be greater than zero"
            );
        }


        Product product =
                productRepository.findById(
                                request.productId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Product not found"
                                )
                        );


        boolean updated =
                productRepository.decreaseStock(
                        request.productId(),
                        request.quantity()
                );

        if(!updated){

            throw new InsufficientStockException(
                    "Insufficient stock for product "
                            + product.getName()
                            + ". Requested: "
                            + request.quantity()
                            + ", Available: "
                            + product.getStock()
            );
        }

        return new OrderItem(
                product,
                request.quantity()
        );
    }

}
