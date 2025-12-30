package com.learn.jpa.repository;

import com.learn.jpa.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Product repository interface
 * 
 * C# Equivalent (Entity Framework Core):
 * public interface IProductRepository {
 *     Task<List<Product>> GetAllAsync();
 *     Task<Product?> GetByIdAsync(int id);
 *     Task<Product> CreateAsync(Product product);
 *     Task<Product?> UpdateAsync(Product product);
 *     Task<bool> DeleteAsync(int id);
 *     Task<List<Product>> FindByNameAsync(string name);
 * }
 * 
 * Spring Data JPA automatically implements this interface!
 * C#: You need to manually implement or use a generic repository pattern
 */
@Repository  // C#: Registered in DI container
public interface ProductRepository extends JpaRepository<Product, Long> {
    // C#: public class ProductRepository : IProductRepository { ... }
    // Spring Data JPA provides implementation automatically!
    
    // Custom query methods (Spring Data JPA generates SQL automatically)
    // C#: public async Task<List<Product>> FindByNameAsync(string name) {
    //     return await _context.Products.Where(p => p.Name.Contains(name)).ToListAsync();
    // }
    List<Product> findByNameContainingIgnoreCase(String name);  // C#: Where(p => p.Name.Contains(name))
    
    List<Product> findByPriceLessThan(Double price);  // C#: Where(p => p.Price < price)
    
    List<Product> findByStockGreaterThan(Integer stock);  // C#: Where(p => p.Stock > stock)
    
    // Custom JPQL query (C#: LINQ to Entities)
    // C#: return await _context.Products.Where(p => p.Price BETWEEN :minPrice AND :maxPrice).ToListAsync();
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findProductsByPriceRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);
    
    // Native SQL query (C#: FromSqlRaw)
    // C#: return await _context.Products.FromSqlRaw("SELECT * FROM products WHERE stock < :threshold").ToListAsync();
    @Query(value = "SELECT * FROM products WHERE stock < :threshold", nativeQuery = true)
    List<Product> findLowStockProducts(@Param("threshold") Integer threshold);
}

