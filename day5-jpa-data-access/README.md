# Day 5: Data Access with Spring Data JPA

## Goal
Work with databases using JPA, similar to Entity Framework Core in C#.

## Topics Covered
- JPA (Java Persistence API) - similar to Entity Framework
- Spring Data JPA repositories
- Entity classes with JPA annotations
- Relationships (@OneToMany, @ManyToOne)
- Custom query methods
- @Query annotation (JPQL and native SQL)
- Database configuration

## Running the Project

```bash
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080`
H2 Console (database viewer): `http://localhost:8080/h2-console`

H2 Console credentials:
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

## API Endpoints

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product
- `GET /api/products/search?name=Laptop` - Search products
- `GET /api/products/price-range?minPrice=50&maxPrice=200` - Find by price range

## Key C# to Spring Data JPA Mappings

| C# (Entity Framework Core) | Spring Data JPA |
|---|---|
| `DbContext` | `JpaRepository` interface |
| `DbSet<T>` | Repository interface extending `JpaRepository<T, ID>` |
| `[Key]` | `@Id` |
| `[Required]` | `@Column(nullable = false)` |
| `[MaxLength(100)]` | `@Column(length = 100)` |
| `[DatabaseGenerated]` | `@GeneratedValue` |
| `[InverseProperty]` | `@OneToMany(mappedBy = "...")` |
| `context.Products.Add(product)` | `repository.save(product)` |
| `context.SaveChanges()` | Automatic with `save()` |
| `context.Products.Where(...)` | `findBy...()` methods |
| `FromSqlRaw()` | `@Query(nativeQuery = true)` |
| LINQ queries | JPQL with `@Query` |

## Spring Data JPA Query Methods

Spring Data JPA automatically generates queries from method names:
- `findByName(String name)` → `WHERE name = ?`
- `findByNameContaining(String name)` → `WHERE name LIKE %?%`
- `findByPriceLessThan(Double price)` → `WHERE price < ?`
- `findByStockGreaterThan(Integer stock)` → `WHERE stock > ?`

