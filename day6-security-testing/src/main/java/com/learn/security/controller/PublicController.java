package com.learn.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public controller (no authentication required)
 * 
 * C# Equivalent: [AllowAnonymous] attribute
 */
@RestController
@RequestMapping("/api/public")
public class PublicController {
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello from public endpoint!";
        // C#: [AllowAnonymous] public IActionResult Hello() { return Ok("Hello"); }
    }
}

