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

The application layer depends only on this abstraction.

The infrastructure layer implements the interface:
@Repository
public class JpaProductRepository implements ProductRepository {

    private final ProductJpaRepository repository;

    public JpaProductRepository(
        ProductJpaRepository repository
    ){
        this.repository = repository;
    }

}

Advantages:
- Business logic is independent from the database.
- Easier unit testing.
- Allows changing persistence technology.
- Follows Dependency Inversion Principle.
In this project the same approach is applied for:
- Products
- Users
- Orders
- Categories

##  2. Differences between JPA and Hibernate and when would you use each?
JPA
JPA (Java Persistence API) is a specification that defines a standard way to map Java objects to relational databases.

It provides:
- Entity mapping
- Persistence context
- Repository concepts
- Query abstraction
Example:
@Entity
public class ProductEntity {

    @Id
    private Long id;

}

JPA itself does not provide the implementation.
Hibernate
Hibernate is an ORM framework that implements the JPA specification.

It provides:
- SQL generation
- Entity lifecycle management
- Caching
- Lazy loading
- Performance optimizations
Spring Boot uses Hibernate as the default JPA implementation.
When to use each?
For enterprise applications I would code against JPA interfaces because it reduces coupling.

Example:
JpaRepository<ProductEntity, Long>

Internally Hibernate handles the persistence.

Hibernate specific features should only be used when advanced functionality is required.

## 3. What advantages does React offer compared to other frontend frameworks?
React provides several advantages:
Component-based architecture
The application can be divided into reusable components.

Example:
- ProductCard
- CartItem
- Header
- Form components
This improves maintainability.
Virtual DOM
React uses a Virtual DOM to optimize rendering performance.

Only required parts of the interface are updated.
Large ecosystem
React has a large ecosystem:
- React Router
- Redux Toolkit
- Testing Library
- Material UI
This allows building scalable applications.
Flexibility
React is a library focused on the UI layer.

Developers can choose:
- State management
- Routing
- Styling solutions
This makes it adaptable to different project requirements.
Strong community and support
React has extensive documentation, libraries and community support.

## 4. Explain how you would organize your time over 2 days to deliver this assignment.
I would divide the work into phases.
Day 1 - Backend and Core Functionality
Morning
Project setup:
- Create Spring Boot project
- Configure PostgreSQL
- Configure Flyway
- Define database model
Implement:
- Users
- Roles
- Categories
- Products
Afternoon
Implement architecture:
- Domain entities
- Repository interfaces
- JPA implementations
- Services
- Controllers
Add:
- JWT authentication
- Security configuration
- Validation
- Exception handling
Day 2 - Frontend and Quality
Morning
Create React application:
- Configure routing
- Configure Redux Toolkit
- Authentication flow
Implement:
- Login
- Product listing
- Product management
- Shopping cart
Afternoon
Complete:
- Order creation
- Order history
- Responsive design
Testing:

Backend:
- Unit tests
- Integration tests
Frontend:
- Component tests
- User interaction tests
Finally:
- Documentation
- Code review
- Bug fixing
- Deployment preparation
