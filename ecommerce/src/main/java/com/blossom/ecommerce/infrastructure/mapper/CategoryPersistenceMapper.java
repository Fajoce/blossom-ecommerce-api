package com.blossom.ecommerce.infrastructure.mapper;

import com.blossom.ecommerce.domain.model.Category;
import com.blossom.ecommerce.infrastructure.entity.CategoryEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryPersistenceMapper {

    Category toDomain(CategoryEntity entity);
    CategoryEntity toEntity(Category category);

}
