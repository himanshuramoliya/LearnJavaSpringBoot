package com.learn.spring.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    public void sendEmail(String message) {
        System.out.println("Sending email: " + message);
    }
}

