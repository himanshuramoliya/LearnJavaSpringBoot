package com.learn.rest.model;

/**
 * User model class
 * 
 * C# Equivalent:
 * public class User {
 *     public long Id { get; set; }
 *     public string Name { get; set; }
 *     public string Email { get; set; }
 * }
 */
public class User {
    
    private Long id;      // C#: public long Id { get; set; }
    private String name;  // C#: public string Name { get; set; }
    private String email; // C#: public string Email { get; set; }
    
    // Default constructor (needed for JSON deserialization)
    public User() {
    }
    
    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    
    // Getters and setters (C#: auto-properties)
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}

