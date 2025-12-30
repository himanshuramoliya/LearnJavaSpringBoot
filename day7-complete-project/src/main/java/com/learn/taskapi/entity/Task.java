package com.learn.taskapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Task entity
 * 
 * C# Equivalent:
 * public class Task {
 *     [Key]
 *     public int Id { get; set; }
 *     
 *     [Required]
 *     [StringLength(200)]
 *     public string Title { get; set; }
 *     
 *     public string? Description { get; set; }
 *     
 *     public bool IsCompleted { get; set; }
 *     
 *     public DateTime CreatedAt { get; set; }
 *     
 *     public DateTime? CompletedAt { get; set; }
 * }
 */
@Entity
@Table(name = "tasks")
public class Task {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    @Column(nullable = false, length = 200)
    private String title;
    
    @Column(length = 1000)
    private String description;
    
    @Column(nullable = false)
    private Boolean isCompleted = false;
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime completedAt;
    
    @PrePersist  // C#: Override SaveChanges or use interceptor
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    public Task() {
    }
    
    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.isCompleted = false;
    }
    
    // Getters and setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Boolean getIsCompleted() {
        return isCompleted;
    }
    
    public void setIsCompleted(Boolean isCompleted) {
        this.isCompleted = isCompleted;
        if (isCompleted && completedAt == null) {
            completedAt = LocalDateTime.now();
        } else if (!isCompleted) {
            completedAt = null;
        }
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getCompletedAt() {
        return completedAt;
    }
    
    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
}

