package com.blossom.ecommerce.infrastructure.repository;

import com.blossom.ecommerce.domain.model.Order;
import com.blossom.ecommerce.domain.repository.OrderRepository;
import com.blossom.ecommerce.infrastructure.entity.OrderEntity;
import com.blossom.ecommerce.infrastructure.entity.OrderItemEntity;
import com.blossom.ecommerce.infrastructure.entity.ProductEntity;
import com.blossom.ecommerce.infrastructure.mapper.OrderItemPersistenceMapper;
import com.blossom.ecommerce.infrastructure.mapper.OrderPersistenceMapper;
import com.blossom.ecommerce.infrastructure.persistence.SpringDataOrderRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class JpaOrderRepository
        implements OrderRepository {
    private final SpringDataOrderRepository repository;
    private final OrderPersistenceMapper mapper;
    private final OrderItemPersistenceMapper orderItemMapper;

    @PersistenceContext
    private EntityManager entityManager;

    public JpaOrderRepository(
            SpringDataOrderRepository repository,
            OrderPersistenceMapper mapper,
            OrderItemPersistenceMapper orderItemMapper
    ){

        this.repository = repository;
        this.mapper = mapper;
        this.orderItemMapper = orderItemMapper;
    }

    @Override
    public Order save(Order order){

        OrderEntity entity =
                mapper.toEntity(order);


        order.getItems()
                .forEach(item -> {

                    OrderItemEntity itemEntity =
                            orderItemMapper.toEntity(item);


                    ProductEntity productEntity =
                            entityManager.getReference(
                                    ProductEntity.class,
                                    item.getProduct().getId()
                            );
                    itemEntity.setProduct(productEntity);

                    entity.addItem(itemEntity);
                });
        OrderEntity saved =
                repository.saveAndFlush(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Order> findById(Long id){
        return repository
                .findById(id)
                .map(mapper::toDomain);

    }

    @Override
    public List<Order> findByUserId(Long userId){
        return repository
                .findByUserIdWithItems(userId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public long count() {

        return repository.count();

    }


    @Override
    public Optional<BigDecimal> sumTotalSales() {

        return repository.sumTotalSales();

    }

    @Override
    public List<Order> findRecentOrders() {

        return repository
                .findTop5ByOrderByCreatedAtDesc()
                .stream()
                .map(mapper::toDomain)
                .toList();

    }
    @Override
    public List<Object[]> getSalesByMonth() {

        return repository.findSalesByMonth();

    }

}