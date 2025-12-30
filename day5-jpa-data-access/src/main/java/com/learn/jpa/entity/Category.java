package com.learn.jpa.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Category entity with one-to-many relationship
 * 
 * C# Equivalent (Entity Framework Core):
 * public class Category {
 *     [Key]
 *     public int Id { get; set; }
 *     
 *     [Required]
 *     public string Name { get; set; }
 *     
 *     [InverseProperty("Category")]
 *     public ICollection<Product> Products { get; set; } = new List<Product>();
 * }
 */
@Entity
@Table(name = "categories")
public class Category {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    // One-to-Many relationship (C#: [InverseProperty("Category")] public ICollection<Product> Products)
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    // C#: public ICollection<Product> Products { get; set; } = new List<Product>();
    private List<Product> products = new ArrayList<>();
    
    public Category() {
    }
    
    public Category(String name) {
        this.name = name;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public List<Product> getProducts() {
        return products;
    }
    
    public void setProducts(List<Product> products) {
        this.products = products;
    }
}

