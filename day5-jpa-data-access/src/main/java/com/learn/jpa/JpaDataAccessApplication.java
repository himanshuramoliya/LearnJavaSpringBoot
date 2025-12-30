package com.learn.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Day 5: Data Access with Spring Data JPA
 * 
 * C# Equivalent: Program.cs with Entity Framework Core
 * var builder = WebApplication.CreateBuilder(args);
 * builder.Services.AddDbContext<AppDbContext>(options => 
 *     options.UseSqlServer(connectionString));
 * builder.Services.AddScoped<IProductRepository, ProductRepository>();
 */
@SpringBootApplication
public class JpaDataAccessApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(JpaDataAccessApplication.class, args);
    }
}

