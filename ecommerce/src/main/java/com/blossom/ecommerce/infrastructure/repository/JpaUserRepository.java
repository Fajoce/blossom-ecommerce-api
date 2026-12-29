package com.blossom.ecommerce.infrastructure.repository;

import com.blossom.ecommerce.domain.model.User;
import com.blossom.ecommerce.domain.repository.UserRepository;
import com.blossom.ecommerce.infrastructure.entity.UserEntity;
import com.blossom.ecommerce.infrastructure.mapper.UserPersistenceMapper;
import com.blossom.ecommerce.infrastructure.persistence.SpringDataUserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserRepository
        implements UserRepository {

    private final SpringDataUserRepository repository;
    private final UserPersistenceMapper mapper;

    public JpaUserRepository(
            SpringDataUserRepository repository,
            UserPersistenceMapper mapper
    ){
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public User save(User user){

        UserEntity entity =
                mapper.toEntity(user);

        UserEntity saved =
                repository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<User> findByEmail(
            String email
    ){

        return repository
                .findByEmail(email)
                .map(mapper::toDomain);

    }

    @Override
    public boolean existsByEmail(
            String email
    ){
        return repository
                .existsByEmail(email);

    }

    @Override
    public Optional<User> findById(Long id){

        return repository
                .findById(id)
                .map(mapper::toDomain);

    }

    @Override
    public long count() {
        return repository.count();
    }


}
