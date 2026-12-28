package com.blossom.ecommerce.presentation.controller;

import com.blossom.ecommerce.application.dto.request.CreateProductRequest;
import com.blossom.ecommerce.application.dto.request.UpdateProductRequest;
import com.blossom.ecommerce.application.dto.response.ProductResponse;
import com.blossom.ecommerce.application.usecase.CreateProductUseCase;

import com.blossom.ecommerce.application.usecase.DeleteProductUseCase;
import com.blossom.ecommerce.application.usecase.GetProductUseCase;
import com.blossom.ecommerce.application.usecase.UpdateProductUseCase;
import com.blossom.ecommerce.presentation.request.ProductSearchRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;


@RestController
@RequestMapping("/api/v1/products")
//@PreAuthorize("hasRole('ADMIN')")
@Tag(
        name = "Products",
        description = "Endpoints for product catalog management"
)
@SecurityRequirement(name = "bearerAuth")
public class ProductController {


    private final CreateProductUseCase createProductUseCase;
    private final GetProductUseCase getProductUseCase;
    private final UpdateProductUseCase updateProductUseCase;
    private final DeleteProductUseCase deleteProductUseCase;


    public ProductController(
            CreateProductUseCase createProductUseCase,
            GetProductUseCase getProductUseCase,
            UpdateProductUseCase updateProductUseCase,
            DeleteProductUseCase deleteProductUseCase
    ) {
        this.createProductUseCase = createProductUseCase;
        this.getProductUseCase = getProductUseCase;
        this.updateProductUseCase = updateProductUseCase;
        this.deleteProductUseCase = deleteProductUseCase;
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Create product",
            description = "Creates a new product in the catalog. Only administrators can perform this operation."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Product successfully created"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid product data"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "User does not have ADMIN role"
            )
    })
    public ResponseEntity<ProductResponse> create(
            @Valid
            @RequestBody
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Product creation data",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = CreateProductRequest.class)
                    )
            )
            CreateProductRequest request
    ){

        ProductResponse response =
                createProductUseCase.execute(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping
    @Operation(
            summary = "Search products",
            description = """
                    Retrieves products using optional filters:
                    - Product name
                    - Category identifier
                    - Minimum price
                    - Maximum price
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Products retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden"
            )
    })
    public ResponseEntity<List<ProductResponse>> search(

            @Parameter(
                    description = "Product name filter",
                    example = "Laptop"
            )
            @RequestParam(required = false)
            String name,


            @Parameter(
                    description = "Category identifier",
                    example = "1"
            )
            @RequestParam(required = false)
            Long categoryId,


            @Parameter(
                    description = "Minimum product price",
                    example = "50000"
            )
            @RequestParam(required = false)
            BigDecimal minPrice,


            @Parameter(
                    description = "Maximum product price",
                    example = "4000000"
            )
            @RequestParam(required = false)
            BigDecimal maxPrice

    ){

        ProductSearchRequest request =
                new ProductSearchRequest(
                        name,
                        categoryId,
                        minPrice,
                        maxPrice
                );


        return ResponseEntity.ok(
                getProductUseCase.execute(request)
        );
    }



    @GetMapping("/{id}")
    @Operation(
            summary = "Find product by id",
            description = "Retrieves a single product using its identifier"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Product found"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found"
            )
    })
    public ResponseEntity<ProductResponse> findById(

            @Parameter(
                    description = "Product identifier",
                    example = "1"
            )
            @PathVariable
            Long id

    ){

        return ResponseEntity.ok(
                getProductUseCase.findById(id)
        );
    }



    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Update product",
            description = "Updates an existing product"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Product updated successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found"
            )
    })
    public ResponseEntity<ProductResponse> update(

            @Parameter(
                    description = "Product identifier",
                    example = "1"
            )
            @PathVariable
            Long id,


            @Valid
            @RequestBody
            UpdateProductRequest request
    ){

        return ResponseEntity.ok(
                updateProductUseCase.execute(
                        id,
                        request
                )
        );
    }



    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Delete product",
            description = "Deletes a product from catalog"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Product deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found"
            )
    })
    public ResponseEntity<Void> delete(

            @Parameter(
                    description = "Product identifier",
                    example = "1"
            )
            @PathVariable
            Long id

    ){

        deleteProductUseCase.execute(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}