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
    @Test
    void should_fail_when_category_does_not_exist() {


        when(categoryRepository.findById(1L))
                .thenReturn(Optional.empty());


        CreateProductRequest request =
                new CreateProductRequest(
                        "Laptop Lenovo",
                        "Business laptop",
                        1L,
                        new BigDecimal("3750000"),
                        10
                );


        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );


        verify(productRepository, never())
                .save(any(Product.class));


        verify(mapper, never())
                .toResponse(any());

    }
    @Test
    void should_fail_when_price_is_negative() {


        CreateProductRequest request =
                new CreateProductRequest(
                        "Laptop Lenovo",
                        "Business laptop",
                        1L,
                        new BigDecimal("-100"),
                        10
                );


        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );


        verify(productRepository, never())
                .save(any(Product.class));

    }
    @Test
    void should_fail_when_stock_is_negative() {


        CreateProductRequest request =
                new CreateProductRequest(
                        "Laptop Lenovo",
                        "Business laptop",
                        1L,
                        new BigDecimal("3750000"),
                        -5
                );


        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );


        verify(productRepository, never())
                .save(any(Product.class));

    }
    @Test
    void should_fail_when_name_is_empty() {


        CreateProductRequest request =
                new CreateProductRequest(
                        "",
                        "Business laptop",
                        1L,
                        new BigDecimal("3750000"),
                        10
                );


        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );


        verify(productRepository, never())
                .save(any(Product.class));

    }
    @Test
    void should_fail_when_category_id_is_null() {

        CreateProductRequest request =
                new CreateProductRequest(
                        "Laptop Lenovo",
                        "Business laptop",
                        null,
                        new BigDecimal("3750000"),
                        10
                );


        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );


        verify(categoryRepository, never())
                .findById(anyLong());

        verify(productRepository, never())
                .save(any(Product.class));
    }
    @Test
    void should_create_product_with_zero_stock() {


        Category category =
                new Category(
                        1L,
                        "Electronics",
                        "Electronic products"
                );


        Product product =
                new Product(
                        1L,
                        "Mouse",
                        "Wireless mouse",
                        category,
                        new BigDecimal("50000"),
                        0
                );


        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));


        when(productRepository.save(any(Product.class)))
                .thenReturn(product);


        ProductResponse response =
                new ProductResponse(
                        1L,
                        "Mouse",
                        "Wireless mouse",
                        1L,
                        "Electronics",
                        new BigDecimal("50000"),
                        0,
                        true
                );


        when(mapper.toResponse(product))
                .thenReturn(response);



        CreateProductRequest request =
                new CreateProductRequest(
                        "Mouse",
                        "Wireless mouse",
                        1L,
                        new BigDecimal("50000"),
                        0
                );


        ProductResponse result =
                service.execute(request);



        assertNotNull(result);

        assertEquals(
                0,
                result.stock()
        );


        verify(productRepository)
                .save(any(Product.class));

    }
    @Test
    void should_fail_when_name_is_null() {


        CreateProductRequest request =
                new CreateProductRequest(
                        null,
                        "Description",
                        1L,
                        new BigDecimal("1000"),
                        10
                );


        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );


        verify(productRepository, never())
                .save(any(Product.class));
    }
    @Test
    void should_fail_when_description_is_empty() {


        CreateProductRequest request =
                new CreateProductRequest(
                        "Laptop",
                        "",
                        1L,
                        new BigDecimal("1000"),
                        10
                );


        assertThrows(
                RuntimeException.class,
                () -> service.execute(request)
        );

    }
    

}