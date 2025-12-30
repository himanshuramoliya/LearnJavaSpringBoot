package com.learn.rest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

/**
 * Global exception handler
 * 
 * C# Equivalent:
 * [ApiController]
 * public class GlobalExceptionHandler : ControllerBase {
 *     [ExceptionHandler(typeof(NotFoundException))]
 *     public ActionResult HandleNotFoundException(NotFoundException ex) {
 *         return NotFound(new { message = ex.Message });
 *     }
 * }
 */
@ControllerAdvice  // C#: Global exception filter or middleware
public class GlobalExceptionHandler {
    
    /**
     * Handle user not found exceptions
     * C#: [ExceptionHandler(typeof(UserNotFoundException))]
     */
    @ExceptionHandler(UserNotFoundException.class)  // C#: [ExceptionHandler(typeof(UserNotFoundException))]
    public ResponseEntity<Map<String, String>> handleUserNotFound(UserNotFoundException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("message", ex.getMessage());
        error.put("status", "404");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        // C#: return NotFound(new { message = ex.Message, status = "404" });
    }
    
    /**
     * Handle general exceptions
     * C#: [ExceptionHandler(typeof(Exception))]
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneralException(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("message", "An error occurred: " + ex.getMessage());
        error.put("status", "500");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        // C#: return StatusCode(500, new { message = ex.Message, status = "500" });
    }
}

/**
 * Custom exception
 * C#: public class UserNotFoundException : Exception { ... }
 */
class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);  // C#: base(message)
    }
}

