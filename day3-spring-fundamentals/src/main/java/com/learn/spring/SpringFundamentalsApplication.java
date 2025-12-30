package com.learn.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 * Day 3: Spring Framework Fundamentals
 * 
 * Main Spring Boot application class
 * 
 * C# Equivalent: Similar to Program.cs in ASP.NET Core
 * public class Program {
 *     public static void Main(string[] args) {
 *         var builder = WebApplication.CreateBuilder(args);
 *         var app = builder.Build();
 *         app.Run();
 *     }
 * }
 */
@SpringBootApplication  // C#: This annotation combines @Configuration, @EnableAutoConfiguration, @ComponentScan
public class SpringFundamentalsApplication {
    
    public static void main(String[] args) {
        // C#: var app = WebApplication.CreateBuilder(args).Build();
        ApplicationContext context = SpringApplication.run(SpringFundamentalsApplication.class, args);
        
        // Demonstrate dependency injection
        UserService userService = context.getBean(UserService.class);
        userService.displayUser();
        
        // Demonstrate different injection types
        OrderService orderService = context.getBean(OrderService.class);
        orderService.processOrder();
    }
}

