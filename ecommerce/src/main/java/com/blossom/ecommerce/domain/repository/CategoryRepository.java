package com.blossom.ecommerce.domain.repository;

import com.blossom.ecommerce.domain.model.Category;
import org.springframework.stereotype.Repository;

import java.util.Optional;


public interface CategoryRepository {
    Optional<Category> findById(
            Long id
    );
    Category save(
            Category category
    );
}
