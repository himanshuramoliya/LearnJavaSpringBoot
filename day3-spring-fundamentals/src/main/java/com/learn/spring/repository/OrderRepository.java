package com.learn.spring.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    
    public String createOrder() {
        return "ORDER-12345";
    }
}

