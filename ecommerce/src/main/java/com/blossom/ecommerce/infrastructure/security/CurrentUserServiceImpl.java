package com.blossom.ecommerce.infrastructure.security;

import com.blossom.ecommerce.application.security.CurrentUserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserServiceImpl
        implements CurrentUserService {
    @Override
    public Long getCurrentUserId() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        AuthenticatedUser user =
                (AuthenticatedUser)
                        authentication.getPrincipal();
        return user.id();
    }
}
