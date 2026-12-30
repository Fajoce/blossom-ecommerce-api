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

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    private User createUser(){

        return new User(
                2L,
                "Fabio",
                "Ortiz",
                "fabio@test.com",
                "123456",
                "CUSTOMER"
        );

    }



    private Product createProduct(){

        return new Product(
                1L,
                "Laptop",
                "Gaming",
                null,
                new BigDecimal("1000"),
                10
        );

    }



    @Test
    void shouldCreateOrderSuccessfully(){


        User user = createUser();

        Product product = createProduct();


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


        verify(productRepository)
                .decreaseStock(
                        1L,
                        2
                );


        verify(orderRepository)
                .save(any());

    }




    @Test
    void shouldThrowExceptionWhenUserDoesNotExist(){


        when(currentUserService.getCurrentUserId())
                .thenReturn(99L);


        when(userRepository.findById(99L))
                .thenReturn(Optional.empty());



        CreateOrderRequest request =
                new CreateOrderRequest(
                        List.of(
                                new OrderItemRequest(
                                        1L,
                                        1
                                )
                        )
                );



        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );



        verify(orderRepository, never())
                .save(any());

    }




    @Test
    void shouldThrowExceptionWhenProductDoesNotExist(){


        User user = createUser();


        when(currentUserService.getCurrentUserId())
                .thenReturn(2L);


        when(userRepository.findById(2L))
                .thenReturn(Optional.of(user));


        when(productRepository.findById(1L))
                .thenReturn(Optional.empty());



        CreateOrderRequest request =
                new CreateOrderRequest(
                        List.of(
                                new OrderItemRequest(
                                        1L,
                                        1
                                )
                        )
                );



        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );



        verify(orderRepository, never())
                .save(any());

    }





    @Test
    void shouldThrowExceptionWhenStockIsInsufficient(){


        User user = createUser();

        Product product = createProduct();



        when(currentUserService.getCurrentUserId())
                .thenReturn(2L);



        when(userRepository.findById(2L))
                .thenReturn(Optional.of(user));


        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));



        when(productRepository.decreaseStock(
                1L,
                20
        ))
                .thenReturn(false);



        CreateOrderRequest request =
                new CreateOrderRequest(
                        List.of(
                                new OrderItemRequest(
                                        1L,
                                        20
                                )
                        )
                );



        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );



        verify(orderRepository, never())
                .save(any());

    }





    @Test
    void shouldCreateOrderWithMultipleProducts(){


        User user = createUser();


        Product product1 = createProduct();


        Product product2 =
                new Product(
                        2L,
                        "Mouse",
                        "Gaming",
                        null,
                        new BigDecimal("200"),
                        20
                );



        when(currentUserService.getCurrentUserId())
                .thenReturn(2L);



        when(userRepository.findById(2L))
                .thenReturn(Optional.of(user));



        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product1));


        when(productRepository.findById(2L))
                .thenReturn(Optional.of(product2));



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
                                ),

                                new OrderItemRequest(
                                        2L,
                                        3
                                )

                        )
                );



        OrderResponse response =
                service.execute(request);



        assertThat(response)
                .isNotNull();



        verify(productRepository)
                .decreaseStock(1L,2);


        verify(productRepository)
                .decreaseStock(2L,3);



        verify(orderRepository)
                .save(any());

    }
    @Test
    void should_fail_when_quantity_is_zero(){

        CreateOrderRequest request =
                new CreateOrderRequest(
                        List.of(
                                new OrderItemRequest(
                                        1L,
                                        0
                                )
                        )
                );


        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );

    }

}