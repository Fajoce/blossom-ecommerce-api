package com.blossom.ecommerce.application.service;


import com.blossom.ecommerce.application.dto.request.CreateProductRequest;
import com.blossom.ecommerce.application.dto.response.ProductResponse;
import com.blossom.ecommerce.application.mapper.ProductMapper;
import com.blossom.ecommerce.domain.model.Category;
import com.blossom.ecommerce.domain.model.Product;
import com.blossom.ecommerce.domain.repository.CategoryRepository;
import com.blossom.ecommerce.domain.repository.ProductRepository;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.math.BigDecimal;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;



@ExtendWith(MockitoExtension.class)
class CreateProductServiceTest {


    @Mock
    private ProductRepository productRepository;


    @Mock
    private CategoryRepository categoryRepository;


    @Mock
    private ProductMapper mapper;


    @InjectMocks
    private CreateProductService service;



    @Test
    void should_create_product_successfully() {


        Category category =
                new Category(
                        1L,
                        "Electronics",
                        "Electronic products"
                );



        when(categoryRepository.findById(1L))
                .thenReturn(
                        Optional.of(category)
                );



        Product product =
                new Product(
                        1L,
                        "Laptop Lenovo",
                        "Business laptop",
                        category,
                        new BigDecimal("3750000"),
                        10
                );



        when(productRepository.save(any(Product.class)))
                .thenReturn(product);
        ProductResponse response =
                new ProductResponse(
                        1L,
                        "Laptop Lenovo",
                        "Business laptop",
                        1L,
                        "Electronics",
                        new BigDecimal("3750000"),
                        10,
                        true
                );

        when(mapper.toResponse(product))
                .thenReturn(response);

        CreateProductRequest request =
                new CreateProductRequest(
                        "Laptop Lenovo",
                        "Business laptop",
                        1L,
                        new BigDecimal("3750000"),
                        10
                );



        ProductResponse result =
                service.execute(request);



        assertNotNull(result);



        assertEquals(
                "Laptop Lenovo",
                result.name()
        );


        assertEquals(
                new BigDecimal("3750000"),
                result.price()
        );



        verify(categoryRepository)
                .findById(1L);



        verify(productRepository)
                .save(any(Product.class));



        verify(mapper)
                .toResponse(product);

    }

}