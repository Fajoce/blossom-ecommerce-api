package com.blossom.ecommerce.infrastructure.mapper;

import com.blossom.ecommerce.domain.model.Order;
import com.blossom.ecommerce.domain.model.User;
import com.blossom.ecommerce.infrastructure.entity.OrderEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
        componentModel = "spring",
        uses = {
                UserPersistenceMapper.class,
                OrderItemPersistenceMapper.class
        }
)
public interface OrderPersistenceMapper {


    @Mapping(
            target = "items",
            ignore = true
    )
    OrderEntity toEntity(Order order);



    default Order toDomain(OrderEntity entity){

        if(entity == null){
            return null;
        }


        User user = new User(
                entity.getUser().getId(),
                entity.getUser().getFirstName(),
                entity.getUser().getLastName(),
                entity.getUser().getEmail(),
                entity.getUser().getPassword(),
                entity.getUser().getRole()

        );


        return new Order(
                entity.getId(),
                user,
                entity.getItems()
                        .stream()
                        .map(this::mapItem)
                        .toList(),
                entity.getTotalAmount(),
                entity.getStatus()
        );

    }



    default com.blossom.ecommerce.domain.model.OrderItem mapItem(
            com.blossom.ecommerce.infrastructure.entity.OrderItemEntity entity
    ){

        return new com.blossom.ecommerce.domain.model.OrderItem(
                new com.blossom.ecommerce.domain.model.Product(
                        entity.getProduct().getId(),
                        entity.getProduct().getName(),
                        entity.getProduct().getDescription(),
                        null,
                        entity.getProduct().getPrice(),
                        entity.getProduct().getStock()
                ),
                entity.getQuantity()
        );

    }

}