package com.blossom.ecommerce.infrastructure.mapper;

import com.blossom.ecommerce.domain.model.OrderItem;
import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.infrastructure.entity.OrderItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
        componentModel = "spring",
        uses = ProductPersistenceMapper.class
)
public interface OrderItemPersistenceMapper {


    @Mapping(
            source = "price",
            target = "unitPrice"
    )
    @Mapping(
            target = "subtotal",
            expression = "java(item.getSubtotal())"
    )
    OrderItemEntity toEntity(OrderItem item);



    default OrderItem toDomain(OrderItemEntity entity){

        Product product =
                new Product(
                        entity.getProduct().getId(),
                        entity.getProduct().getName(),
                        entity.getProduct().getDescription(),
                        null,
                        entity.getProduct().getPrice(),
                        entity.getProduct().getStock()
                );


        return new OrderItem(
                product,
                entity.getQuantity()
        );

    }

}