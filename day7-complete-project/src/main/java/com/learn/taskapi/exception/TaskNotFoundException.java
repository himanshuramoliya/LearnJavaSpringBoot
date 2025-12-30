package com.learn.taskapi.exception;

/**
 * Custom exception for task not found
 * 
 * C# Equivalent: public class TaskNotFoundException : Exception { ... }
 */
public class TaskNotFoundException extends RuntimeException {
    
    public TaskNotFoundException(String message) {
        super(message);
    }
}

