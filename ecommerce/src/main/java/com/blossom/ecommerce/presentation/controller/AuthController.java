package com.blossom.ecommerce.presentation.controller;

import com.blossom.ecommerce.application.auth.LoginService;
import com.blossom.ecommerce.application.dto.request.LoginRequest;
import com.blossom.ecommerce.application.dto.request.RegisterRequest;
import com.blossom.ecommerce.application.dto.response.LoginResponse;
import com.blossom.ecommerce.application.dto.response.UserResponse;
import com.blossom.ecommerce.application.usecase.RegisterUserUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(
        name = "Authentication",
        description = "User registration and authentication endpoints"
)
public class AuthController {
    private final RegisterUserUseCase registerUserUseCase;
    private final LoginService service;

    public AuthController(
            RegisterUserUseCase registerUserUseCase,
            LoginService service
    ){
        this.registerUserUseCase = registerUserUseCase;
        this.service = service;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Register a new user",
            description = """
                    Creates a new user account.
                    
                    The user can authenticate afterwards using
                    the login endpoint to obtain a JWT token.
                    """
    )
    @ApiResponses({

            @ApiResponse(
                    responseCode = "201",
                    description = "User registered successfully"
            ),

            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid registration data"
            ),

            @ApiResponse(
                    responseCode = "409",
                    description = "User already exists"
            )

    })
    public UserResponse register(

            @Valid
            @org.springframework.web.bind.annotation.RequestBody
            RegisterRequest request

    ){

        return registerUserUseCase.execute(request);
    }

    @PostMapping("/login")
    @Operation(
            summary = "Authenticate user",
            description = """
                    Authenticates a user using username and password.
                    
                    Returns a JWT token that must be sent as:
                    
                    Authorization: Bearer <token>
                    """
    )
    @ApiResponses({

            @ApiResponse(
                    responseCode = "200",
                    description = "Authentication successful"
            ),

            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid login request"
            ),

            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid username or password"
            )

    })
    public LoginResponse login(

            @org.springframework.web.bind.annotation.RequestBody
            LoginRequest request

    ){

        return service.login(request);
    }

}