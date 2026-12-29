package com.blossom.ecommerce.application.usecase;

import com.blossom.ecommerce.application.dto.response.SalesChartResponse;
import com.blossom.ecommerce.domain.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.List;

public class GetSalesChartUseCase {


    private final OrderRepository repository;


    public GetSalesChartUseCase(
            OrderRepository repository
    ){

        this.repository = repository;

    }


    public List<SalesChartResponse> execute(){


        return repository.getSalesByMonth()
                .stream()
                .map(row ->
                        new SalesChartResponse(

                                getMonthName(
                                        ((Number)row[0]).intValue()
                                ),

                                new BigDecimal(
                                        row[1].toString()
                                )

                        )
                )
                .toList();

    }


    private String getMonthName(int month){

        return switch(month){

            case 1 -> "Jan";
            case 2 -> "Feb";
            case 3 -> "Mar";
            case 4 -> "Apr";
            case 5 -> "May";
            case 6 -> "Jun";
            case 7 -> "Jul";
            case 8 -> "Aug";
            case 9 -> "Sep";
            case 10 -> "Oct";
            case 11 -> "Nov";
            case 12 -> "Dec";

            default -> "";

        };

    }

}