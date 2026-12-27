# Theoretical Questions

## 1. Explain how you would implement the Repository pattern in this project.

In this project the Repository Pattern is implemented to separate business logic from data access logic.

The domain layer defines repository interfaces, while the infrastructure layer provides the implementation using Spring Data JPA.

Example:

Domain:

```java
public interface ProductRepository {

    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll();

    void delete(Long id);
}
