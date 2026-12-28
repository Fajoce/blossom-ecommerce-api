package com.blossom.ecommerce.infrastructure.mapper;

import com.blossom.ecommerce.domain.model.User;
import com.blossom.ecommerce.infrastructure.entity.UserEntity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {
    default User toDomain(UserEntity entity){
        if(entity == null){
            return null;
        }
        return new User(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getPassword(),
                entity.getRole()
        );

    }
    UserEntity toEntity(User user);
}