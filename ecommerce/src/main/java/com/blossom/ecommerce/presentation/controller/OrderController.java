package com.blossom.ecommerce.presentation.controller;

import com.blossom.ecommerce.application.dto.request.CreateOrderRequest;
import com.blossom.ecommerce.application.dto.response.OrderResponse;
import com.blossom.ecommerce.application.usecase.CreateOrderUseCase;
import com.blossom.ecommerce.application.usecase.GetOrderByIdUseCase;
import com.blossom.ecommerce.application.usecase.GetUserOrdersUseCase;
import com.blossom.ecommerce.infrastructure.security.AuthenticatedUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@Tag(
        name = "Orders",
        description = "Customer order management endpoints"
)
@SecurityRequirement(name = "bearerAuth")
public class OrderController {
    private final CreateOrderUseCase createOrderUseCase;
    private final GetUserOrdersUseCase getUserOrdersUseCase;
    private final GetOrderByIdUseCase getOrderByIdUseCase;

    public OrderController(
            CreateOrderUseCase createOrderUseCase,
            GetUserOrdersUseCase getUserOrdersUseCase, GetOrderByIdUseCase getOrderByIdUseCase
    ){

        this.createOrderUseCase = createOrderUseCase;
        this.getUserOrdersUseCase = getUserOrdersUseCase;

        this.getOrderByIdUseCase = getOrderByIdUseCase;
    }

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    @Operation(
            summary = "Create a new order",
            description = """
                    Creates a new customer order.
                    
                    The authenticated customer can create an order
                    containing one or more products.
                    """
    )
    @ApiResponses({

            @ApiResponse(
                    responseCode = "201",
                    description = "Order created successfully"
            ),

            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid order data"
            ),

            @ApiResponse(
                    responseCode = "401",
                    description = "User is not authenticated"
            ),

            @ApiResponse(
                    responseCode = "403",
                    description = "Only customers can create orders"
            )

    })
    public ResponseEntity<OrderResponse> create(

            @Valid
            @RequestBody
            CreateOrderRequest request

    ){

        OrderResponse response =
                createOrderUseCase.execute(request);


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
      @Operation(
            summary = "Get authenticated user's orders by id",
            description = """
                    Retrieves all orders by id belonging to the currently authenticated customer.
                    
                    The customer identity is extracted from the JWT token.
                    """
    )
    @ApiResponses({

            @ApiResponse(
                    responseCode = "200",
                    description = "Orders retrieved successfully"
            ),

            @ApiResponse(
                    responseCode = "401",
                    description = "User is not authenticated"
            ),

            @ApiResponse(
                    responseCode = "403",
                    description = "Only customers can access their orders"
            )

    })
    public ResponseEntity<OrderResponse> findById(
            @PathVariable Long id
    ) {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        AuthenticatedUser user =
                (AuthenticatedUser) authentication.getPrincipal();

        return ResponseEntity.ok(
                getOrderByIdUseCase.execute(
                        id,
                        user.id()
                )
        );

    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    @Operation(
            summary = "Get authenticated user's orders",
            description = """
                    Retrieves all orders belonging to the currently authenticated customer.
                    
                    The customer identity is extracted from the JWT token.
                    """
    )
    @ApiResponses({

            @ApiResponse(
                    responseCode = "200",
                    description = "Orders retrieved successfully"
            ),

            @ApiResponse(
                    responseCode = "401",
                    description = "User is not authenticated"
            ),

            @ApiResponse(
                    responseCode = "403",
                    description = "Only customers can access their orders"
            )

    })
    public ResponseEntity<List<OrderResponse>> myOrders() {


        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();


        AuthenticatedUser user =
                (AuthenticatedUser) authentication.getPrincipal();


        return ResponseEntity.ok(
                getUserOrdersUseCase.execute(user.id())
        );
    }

}