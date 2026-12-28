package com.blossom.ecommerce.application.service;

import com.blossom.ecommerce.application.dto.request.RegisterRequest;
import com.blossom.ecommerce.application.dto.response.UserResponse;
import com.blossom.ecommerce.application.usecase.RegisterUserUseCase;
import com.blossom.ecommerce.domain.model.User;
import com.blossom.ecommerce.domain.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterUserService
        implements RegisterUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse execute(
            RegisterRequest request
    ){


        if(userRepository.existsByEmail(
                request.email()
        )){
            throw new RuntimeException(
                    "Email already registered"
            );
        }

        User user =
                new User(
                        null,
                        request.firstName(),
                        request.lastName(),
                        request.email(),
                        passwordEncoder.encode(
                                request.password()
                        ),
                        request.role()
                );
        User saved =
                userRepository.save(user);
        return new UserResponse(
                saved.getId(),
                saved.getFirstName(),
                saved.getLastName(),
                saved.getEmail()
        );
    }
}
