package com.blossom.ecommerce.presentation.controller;

import com.blossom.ecommerce.application.dto.request.CreateOrderRequest;
import com.blossom.ecommerce.application.dto.response.OrderResponse;
import com.blossom.ecommerce.application.usecase.CreateOrderUseCase;

import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.junit.jupiter.api.extension.ExtendWith;

import org.springframework.http.ResponseEntity;


import java.math.BigDecimal;
import java.util.List;


import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class OrderControllerTest {
    @Mock
    private CreateOrderUseCase createOrderUseCase;
    @InjectMocks
    private OrderController controller;

    @Test
    void shouldCreateOrderSuccessfully(){

        OrderResponse response =
                new OrderResponse(
                        1L,
                        2L,
                        "Nicolle",
                        "nicolle@test.com",
                        "CREATED",
                        new BigDecimal("2000"),
                        List.of(),
                        null
                );


        when(createOrderUseCase.execute(any()))
                .thenReturn(response);



        ResponseEntity<OrderResponse> result =
                controller.create(
                        new CreateOrderRequest(
                                List.of()
                        )
                );



        assertThat(result.getStatusCode().value())
                .isEqualTo(201);


        assertThat(result.getBody())
                .isNotNull();



        verify(createOrderUseCase)
                .execute(any());

    }

}
