package com.blossom.ecommerce.application.auth;

import com.blossom.ecommerce.application.dto.request.LoginRequest;
import com.blossom.ecommerce.application.dto.response.LoginResponse;
import com.blossom.ecommerce.domain.model.User;
import com.blossom.ecommerce.domain.repository.UserRepository;
import com.blossom.ecommerce.infrastructure.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ){

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;

    }

    public LoginResponse login(
            LoginRequest request
    ){
        User user =
                userRepository
                        .findByEmail(request.email())
                        .orElseThrow(
                                () ->
                                        new RuntimeException(
                                                "Invalid credentials"
                                        )
                        );
        System.out.println("EMAIL BD: " + user.getEmail());
        System.out.println("PASSWORD BD: " + user.getPassword());
        System.out.println("PASSWORD REQUEST: " + request.password());

        if(!passwordEncoder.matches(
                request.password(),
                user.getPassword()
        )){

            throw new RuntimeException(
                    "Invalid credentials"
            );

        }
        String token =
                jwtService.generateToken(user);
        return new LoginResponse(token);

    }

}
