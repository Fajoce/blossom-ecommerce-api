package com.blossom.ecommerce.application.service.usecase;

import com.blossom.ecommerce.application.dto.response.SalesChartResponse;
import com.blossom.ecommerce.application.usecase.GetSalesChartUseCase;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


class GetSalesChartUseCaseTest {


    @Test
    void shouldReturnSalesByMonth() {

        OrderRepository repository =
                mock(OrderRepository.class);


        when(repository.getSalesByMonth())
                .thenReturn(
                        List.<Object[]>of(
                                new Object[]{
                                        BigDecimal.valueOf(12),
                                        BigDecimal.valueOf(500000)
                                }
                        )
                );


        GetSalesChartUseCase useCase =
                new GetSalesChartUseCase(repository);


        List<SalesChartResponse> result =
                useCase.execute();


        assertEquals(1, result.size());

        assertEquals(
                "Dec",
                result.get(0).month()
        );

        assertEquals(
                BigDecimal.valueOf(500000),
                result.get(0).sales()
        );


        verify(repository)
                .getSalesByMonth();

    }
    @Test
    void shouldReturnEmptyListWhenNoSales(){

        OrderRepository repository =
                mock(OrderRepository.class);


        when(repository.getSalesByMonth())
                .thenReturn(List.of());


        GetSalesChartUseCase useCase =
                new GetSalesChartUseCase(repository);


        var result = useCase.execute();


        assertTrue(result.isEmpty());


        verify(repository)
                .getSalesByMonth();

    }

}
