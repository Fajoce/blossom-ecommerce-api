package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.request.CreateOrderRequest;
import com.blossom.ecommerce.application.dto.request.OrderItemRequest;
import com.blossom.ecommerce.application.dto.response.OrderResponse;
import com.blossom.ecommerce.application.security.CurrentUserService;
import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.domain.model.User;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import com.blossom.ecommerce.domain.repository.ProductRepository;
import com.blossom.ecommerce.domain.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CreateOrderServiceTest {
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private CurrentUserService currentUserService;


    @InjectMocks
    private CreateOrderService service;



    @Test
    void shouldCreateOrderSuccessfully(){


        User user =
                new User(
                        2L,
                        "Fabio",
                        "Ortiz",
                        "fabio@test.com",
                        "123456",
                        "CUSTOMER"
                );


        Product product =
                new Product(
                        1L,
                        "Laptop",
                        "Gaming",
                        null,
                        new BigDecimal("1000"),
                        10
                );


        when(currentUserService.getCurrentUserId())
                .thenReturn(2L);


        when(userRepository.findById(2L))
                .thenReturn(Optional.of(user));


        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(productRepository.decreaseStock(
                anyLong(),
                anyInt()
        ))
                .thenReturn(true);

        when(orderRepository.save(any()))
                .thenAnswer(invocation ->
                        invocation.getArgument(0)
                );



        CreateOrderRequest request =
                new CreateOrderRequest(
                        List.of(
                                new OrderItemRequest(
                                        1L,
                                        2
                                )
                        )
                );


        OrderResponse response =
                service.execute(request);



        assertThat(response)
                .isNotNull();


        assertThat(response.userId())
                .isEqualTo(2L);



        verify(productRepository)
                .findById(1L);


        verify(orderRepository)
                .save(any());

    }

}
