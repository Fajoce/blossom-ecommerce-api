package com.blossom.ecommerce.infrastructure.repository;

import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.domain.repository.ProductRepository;
import com.blossom.ecommerce.infrastructure.entity.ProductEntity;
import com.blossom.ecommerce.infrastructure.mapper.ProductPersistenceMapper;
import com.blossom.ecommerce.infrastructure.persistence.SpringDataProductRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Repository
public class JpaProductRepository
        implements ProductRepository {
    private final SpringDataProductRepository repository;
    private final ProductPersistenceMapper mapper;
    public JpaProductRepository(
            SpringDataProductRepository repository,
            ProductPersistenceMapper mapper
    ){
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Product save(Product product){
        ProductEntity entity =
                mapper.toEntity(product);
        ProductEntity saved =
                repository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Product> findById(Long id){
        return repository
                .findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Product> findAll(){
        return repository
                .findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Product> findByNameContaining(
            String name
    ){
        return repository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(mapper::toDomain)
                .toList();

    }
    @Override
    public List<Product> findByCategory(
            Long categoryId
    ){
        return repository
                .findByCategoryId(categoryId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Product> findByPriceBetween(
            BigDecimal minPrice,
            BigDecimal maxPrice
    ){

        return repository
                .findByPriceBetween(
                        minPrice,
                        maxPrice
                )
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Product> search(
            String name,
            Long categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice
    ) {

        List<ProductEntity> products;


        if (name != null
                && categoryId != null
                && minPrice != null
                && maxPrice != null) {


            products =
                    repository
                            .findByNameContainingIgnoreCaseAndCategoryIdAndPriceBetween(
                                    name,
                                    categoryId,
                                    minPrice,
                                    maxPrice
                            );


        } else if (name != null) {


            products =
                    repository
                            .findByNameContainingIgnoreCase(name);


        } else if (categoryId != null) {


            products =
                    repository
                            .findByCategoryId(categoryId);


        } else if (minPrice != null
                && maxPrice != null) {


            products =
                    repository
                            .findByPriceBetween(
                                    minPrice,
                                    maxPrice
                            );


        } else {


            products =
                    repository.findAll();

        }


        return products.stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void delete(Product product){
        ProductEntity entity =
                mapper.toEntity(product);
        repository.delete(entity);
    }

    @Override
    public boolean decreaseStock(Long id, Integer quantity) {

        int updated =
                repository.decreaseStock(
                        id,
                        quantity
                );

        return updated > 0;
    }

    @Override
    public long count() {
        return repository.count();
    }


    @Override
    public long countByStockLessThanEqual(Integer stock) {
        return repository.countByStockLessThanEqual(stock);
    }

}