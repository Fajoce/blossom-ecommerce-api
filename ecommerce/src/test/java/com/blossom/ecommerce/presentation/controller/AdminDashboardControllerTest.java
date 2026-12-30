package com.blossom.ecommerce.presentation.controller;

import com.blossom.ecommerce.application.dto.response.SalesChartResponse;
import com.blossom.ecommerce.application.usecase.GetSalesChartUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class AdminDashboardControllerTest {

    @Test
    void shouldReturnSalesChart() throws Exception {
        GetSalesChartUseCase useCase =
                org.mockito.Mockito.mock(
                        GetSalesChartUseCase.class
                );


        AdminDashboardController controller =
                new AdminDashboardController(
                        null,
                        null,
                        useCase
                );


        MockMvc mockMvc =
                MockMvcBuilders
                        .standaloneSetup(controller)
                        .build();


        when(useCase.execute())
                .thenReturn(
                        List.of(
                                new SalesChartResponse(
                                        "Dec",
                                        BigDecimal.valueOf(100000)
                                )
                        )
                );


        mockMvc.perform(
                        get("/api/v1/admin/sales")
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].month")
                        .value("Dec"))
                .andExpect(jsonPath("$[0].sales")
                        .value(100000));

    }

}
