package com.blossom.ecommerce.infrastructure.persistence;

import com.blossom.ecommerce.infrastructure.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SpringDataCategoryRepository
            extends JpaRepository<CategoryEntity, Long> {

    }

