package com.blossom.ecommerce.presentation.controller;

import com.blossom.ecommerce.application.dto.response.DashboardResponse;
import com.blossom.ecommerce.application.dto.response.SalesChartResponse;
import com.blossom.ecommerce.application.usecase.GetDashboardUseCase;
import com.blossom.ecommerce.application.usecase.GetRecentOrdersUseCase;
import com.blossom.ecommerce.application.usecase.GetSalesChartUseCase;
import com.blossom.ecommerce.domain.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")

public class AdminDashboardController {


    private final GetDashboardUseCase useCase;
    private final GetRecentOrdersUseCase useCaseRecent;
    private  final GetSalesChartUseCase useCaseSales;

    public AdminDashboardController(GetDashboardUseCase useCase, GetRecentOrdersUseCase useCaseRecent, GetSalesChartUseCase useCaseSales) {
        this.useCase = useCase;
        this.useCaseRecent = useCaseRecent;
        this.useCaseSales = useCaseSales;
    }

    @GetMapping("/recent")
    public List<Order> getRecentOrders(){

        return useCaseRecent.execute();

    }
    @GetMapping("/dashboard")
    public DashboardResponse dashboard(){

        return useCase.execute();
    }
    @GetMapping("/sales")
    public List<SalesChartResponse> getSales(){

        return useCaseSales.execute();

    }

}
