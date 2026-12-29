package com.blossom.ecommerce.domain.repository;

import com.blossom.ecommerce.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByEmail(
            String email
    );
    boolean existsByEmail(
            String email
    );
    Optional<User> findById(Long id);
    long count();
}
