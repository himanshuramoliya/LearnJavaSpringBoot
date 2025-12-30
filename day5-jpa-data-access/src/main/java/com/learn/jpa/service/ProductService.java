package com.learn.jpa.service;

import com.learn.jpa.entity.Product;
import com.learn.jpa.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Product service layer
 * 
 * C# Equivalent:
 * public interface IProductService {
 *     Task<List<Product>> GetAllAsync();
 *     Task<Product?> GetByIdAsync(long id);
 *     Task<Product> CreateAsync(Product product);
 *     Task<Product?> UpdateAsync(long id, Product product);
 *     Task<bool> DeleteAsync(long id);
 * }
 * public class ProductService : IProductService {
 *     private readonly IProductRepository _repository;
 *     public ProductService(IProductRepository repository) { ... }
 * }
 */
@Service  // C#: Registered in DI container
@Transactional  // C#: [Transactional] or handled by DbContext.SaveChanges()
public class ProductService {
    
    private final ProductRepository productRepository;  // C#: private readonly IProductRepository _repository;
    
    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    /**
     * Get all products
     * C#: public async Task<List<Product>> GetAllAsync() {
     *     return await _repository.GetAllAsync();
     * }
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();  // C#: await _repository.GetAllAsync();
    }
    
    /**
     * Get product by ID
     * C#: public async Task<Product?> GetByIdAsync(long id) {
     *     return await _repository.GetByIdAsync(id);
     * }
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);  // C#: return await _repository.GetByIdAsync(id);
    }
    
    /**
     * Create product
     * C#: public async Task<Product> CreateAsync(Product product) {
     *     return await _repository.CreateAsync(product);
     * }
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);  // C#: await _repository.CreateAsync(product); await _context.SaveChangesAsync();
    }
    
    /**
     * Update product
     * C#: public async Task<Product?> UpdateAsync(long id, Product product) {
     *     var existing = await _repository.GetByIdAsync(id);
     *     if (existing == null) return null;
     *     existing.Name = product.Name;
     *     return await _repository.UpdateAsync(existing);
     * }
     */
    public Optional<Product> updateProduct(Long id, Product product) {
        Optional<Product> existing = productRepository.findById(id);
        if (existing.isPresent()) {
            Product productToUpdate = existing.get();
            productToUpdate.setName(product.getName());
            productToUpdate.setPrice(product.getPrice());
            productToUpdate.setStock(product.getStock());
            return Optional.of(productRepository.save(productToUpdate));  // C#: await _context.SaveChangesAsync();
        }
        return Optional.empty();
    }
    
    /**
     * Delete product
     * C#: public async Task<bool> DeleteAsync(long id) {
     *     var product = await _repository.GetByIdAsync(id);
     *     if (product == null) return false;
     *     await _repository.DeleteAsync(id);
     *     return true;
     * }
     */
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);  // C#: await _repository.DeleteAsync(id);
            return true;
        }
        return false;
    }
    
    /**
     * Search products by name
     * C#: public async Task<List<Product>> SearchByNameAsync(string name) {
     *     return await _repository.FindByNameAsync(name);
     * }
     */
    public List<Product> searchProductsByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);  // C#: await _repository.FindByNameAsync(name);
    }
    
    /**
     * Find products by price range
     * C#: public async Task<List<Product>> FindByPriceRangeAsync(decimal minPrice, decimal maxPrice) {
     *     return await _repository.FindByPriceRangeAsync(minPrice, maxPrice);
     * }
     */
    public List<Product> findProductsByPriceRange(Double minPrice, Double maxPrice) {
        return productRepository.findProductsByPriceRange(minPrice, maxPrice);
    }
}

