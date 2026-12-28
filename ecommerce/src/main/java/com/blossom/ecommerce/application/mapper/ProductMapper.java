package com.blossom.ecommerce.application.mapper;

import com.blossom.ecommerce.application.dto.response.ProductResponse;
import com.blossom.ecommerce.domain.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse toResponse(Product product);
}
