package com.learn.security.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * User model with validation
 * 
 * C# Equivalent:
 * public class User {
 *     [Required]
 *     [StringLength(50)]
 *     public string Username { get; set; }
 *     
 *     [Required]
 *     [EmailAddress]
 *     public string Email { get; set; }
 *     
 *     [Required]
 *     [MinLength(6)]
 *     public string Password { get; set; }
 * }
 */
public class User {
    
    @NotBlank(message = "Username is required")  // C#: [Required]
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")  // C#: [StringLength(50)]
    private String username;
    
    @NotBlank(message = "Email is required")  // C#: [Required]
    @Email(message = "Email should be valid")  // C#: [EmailAddress]
    private String email;
    
    @NotBlank(message = "Password is required")  // C#: [Required]
    @Size(min = 6, message = "Password must be at least 6 characters")  // C#: [MinLength(6)]
    private String password;
    
    public User() {
    }
    
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }
    
    // Getters and setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}

