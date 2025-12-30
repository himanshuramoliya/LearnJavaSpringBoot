package com.learn.taskapi.service;

import com.learn.taskapi.entity.Task;
import com.learn.taskapi.exception.TaskNotFoundException;
import com.learn.taskapi.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TaskService
 * 
 * C# Equivalent: xUnit/NUnit tests with Moq
 */
class TaskServiceTest {
    
    @Mock
    private TaskRepository taskRepository;
    
    @InjectMocks
    private TaskService taskService;
    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    void getTaskById_ReturnsTask_WhenExists() {
        // Arrange
        Long taskId = 1L;
        Task task = new Task("Test Task", "Test Description");
        task.setId(taskId);
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        
        // Act
        Task result = taskService.getTaskById(taskId);
        
        // Assert
        assertNotNull(result);
        assertEquals(taskId, result.getId());
        verify(taskRepository, times(1)).findById(taskId);
    }
    
    @Test
    void getTaskById_ThrowsException_WhenNotFound() {
        // Arrange
        Long taskId = 999L;
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(TaskNotFoundException.class, () -> taskService.getTaskById(taskId));
    }
    
    @Test
    void createTask_SavesAndReturnsTask() {
        // Arrange
        Task task = new Task("New Task", "New Description");
        when(taskRepository.save(any(Task.class))).thenReturn(task);
        
        // Act
        Task result = taskService.createTask(task);
        
        // Assert
        assertNotNull(result);
        verify(taskRepository, times(1)).save(task);
    }
}

