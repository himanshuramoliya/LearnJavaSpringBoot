package com.learn.taskapi.repository;

import com.learn.taskapi.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Task repository
 * 
 * C# Equivalent: IRepository<Task> or DbSet<Task>
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    List<Task> findByIsCompleted(Boolean isCompleted);
    
    List<Task> findByTitleContainingIgnoreCase(String title);
}

