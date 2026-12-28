package com.blossom.ecommerce.infrastructure;

import com.blossom.ecommerce.domain.model.Category;
import com.blossom.ecommerce.infrastructure.entity.CategoryEntity;

import com.blossom.ecommerce.infrastructure.mapper.CategoryPersistenceMapper;
import com.blossom.ecommerce.infrastructure.mapper.CategoryPersistenceMapperImpl;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CategoryPersistenceMapperTest {
    private final CategoryPersistenceMapper mapper =
            new CategoryPersistenceMapperImpl();

    @Test
    void shouldMapCategoryEntityToDomain() {
        CategoryEntity entity = new CategoryEntity();
        entity.setId(1L);
        entity.setName("Electronics");
        entity.setDescription("Electronic products");
        entity.setActive(true);

        Category category =
                mapper.toDomain(entity);
        assertThat(category)
                .isNotNull();

        assertThat(category.getId())
                .isEqualTo(1L);

        assertThat(category.getName())
                .isEqualTo("Electronics");

    }

    @Test
    void shouldMapCategoryDomainToEntity() {
        Category category =
                new Category(
                        1L,
                        "Electronics",
                        "Electronics for home"
                );

        CategoryEntity entity =
                mapper.toEntity(category);
        assertThat(entity)
                .isNotNull();
        assertThat(entity.getId())
                .isEqualTo(1L);

        assertThat(entity.getName())
                .isEqualTo("Electronics");

    }

}
