package com.learn.spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service demonstrating different injection patterns
 * 
 * C# Equivalent:
 * public class OrderService {
 *     private readonly IOrderRepository _orderRepository;
 *     private readonly IEmailService _emailService;
 *     
 *     public OrderService(IOrderRepository orderRepository, IEmailService emailService) {
 *         _orderRepository = orderRepository;
 *         _emailService = emailService;
 *     }
 * }
 */
@Service
public class OrderService {
    
    private final OrderRepository orderRepository;  // C#: private readonly IOrderRepository _orderRepository;
    private final EmailService emailService;        // C#: private readonly IEmailService _emailService;
    
    // Constructor injection (BEST PRACTICE - same as C#)
    // C#: public OrderService(IOrderRepository orderRepository, IEmailService emailService)
    @Autowired  // Optional in Spring Boot 4.3+ if only one constructor
    public OrderService(OrderRepository orderRepository, EmailService emailService) {
        this.orderRepository = orderRepository;
        this.emailService = emailService;
    }
    
    public void processOrder() {
        String order = orderRepository.createOrder();
        emailService.sendEmail("Order created: " + order);
        System.out.println("Order processed successfully");
        // C#: var order = _orderRepository.CreateOrder();
        //     _emailService.SendEmail($"Order created: {order}");
        //     Console.WriteLine("Order processed successfully");
    }
}

