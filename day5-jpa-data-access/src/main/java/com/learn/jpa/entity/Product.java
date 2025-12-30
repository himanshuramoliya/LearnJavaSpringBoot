package com.learn.jpa.entity;

import jakarta.persistence.*;

/**
 * Product entity class
 * 
 * C# Equivalent (Entity Framework Core):
 * public class Product {
 *     [Key]
 *     public int Id { get; set; }
 *     
 *     [Required]
 *     [MaxLength(100)]
 *     public string Name { get; set; }
 *     
 *     [Column(TypeName = "decimal(18,2)")]
 *     public decimal Price { get; set; }
 *     
 *     public int Stock { get; set; }
 * }
 */
@Entity  // C#: [Table("Products")] or DbSet<Product> in DbContext
@Table(name = "products")  // C#: [Table("Products")]
public class Product {
    
    @Id  // C#: [Key]
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // C#: [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
    private Long id;  // C#: public int Id { get; set; }
    
    @Column(nullable = false, length = 100)  // C#: [Required, MaxLength(100)]
    private String name;  // C#: public string Name { get; set; }
    
    @Column(nullable = false, precision = 18, scale = 2)  // C#: [Column(TypeName = "decimal(18,2)")]
    private Double price;  // C#: public decimal Price { get; set; }
    
    @Column(nullable = false)  // C#: [Required]
    private Integer stock;  // C#: public int Stock { get; set; }
    
    // Default constructor (required by JPA)
    public Product() {
    }
    
    public Product(String name, Double price, Integer stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    
    // Getters and setters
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
    
    public Double getPrice() {
        return price;
    }
    
    public void setPrice(Double price) {
        this.price = price;
    }
    
    public Integer getStock() {
        return stock;
    }
    
    public void setStock(Integer stock) {
        this.stock = stock;
    }
}

