package com.blossom.ecommerce.infrastructure.mapper;

import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.infrastructure.entity.ProductEntity;
import org.mapstruct.Mapper;

@Mapper(
        componentModel = "spring",
        uses = CategoryPersistenceMapper.class
)
public interface ProductPersistenceMapper {

    ProductEntity toEntity(Product product);
    Product toDomain(ProductEntity entity);

}
