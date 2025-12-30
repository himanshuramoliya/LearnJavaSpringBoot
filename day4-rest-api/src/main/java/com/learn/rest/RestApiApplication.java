package com.learn.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Day 4: Building REST APIs with Spring Boot
 * 
 * C# Equivalent: Program.cs in ASP.NET Core Web API
 * var builder = WebApplication.CreateBuilder(args);
 * builder.Services.AddControllers();
 * var app = builder.Build();
 * app.MapControllers();
 * app.Run();
 */
@SpringBootApplication
public class RestApiApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(RestApiApplication.class, args);
    }
}

