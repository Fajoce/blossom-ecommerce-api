package com.blossom.ecommerce.infrastructure.repository;

import com.blossom.ecommerce.domain.model.Category;
import com.blossom.ecommerce.domain.repository.CategoryRepository;
import com.blossom.ecommerce.infrastructure.entity.CategoryEntity;
import com.blossom.ecommerce.infrastructure.mapper.CategoryPersistenceMapper;
import com.blossom.ecommerce.infrastructure.persistence.SpringDataCategoryRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaCategoryRepository
        implements CategoryRepository {


    private final SpringDataCategoryRepository repository;

    private final CategoryPersistenceMapper mapper;


    public JpaCategoryRepository(
            SpringDataCategoryRepository repository,
            CategoryPersistenceMapper mapper
    ){
        this.repository = repository;
        this.mapper = mapper;
    }


    @Override
    public Category save(Category category){

        CategoryEntity entity =
                mapper.toEntity(category);


        CategoryEntity saved =
                repository.save(entity);


        return mapper.toDomain(saved);
    }


    @Override
    public Optional<Category> findById(Long id){

        return repository
                .findById(id)
                .map(mapper::toDomain);
    }



    public List<Category> findAll(){

        return repository
                .findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }



    public void delete(Category category){

        CategoryEntity entity =
                mapper.toEntity(category);

        repository.delete(entity);
    }

}