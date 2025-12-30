package com.learn.security.controller;

import com.learn.security.model.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * User controller with authentication required
 * 
 * C# Equivalent:
 * [Authorize]
 * [ApiController]
 * [Route("api/[controller]")]
 * public class UserController : ControllerBase { ... }
 */
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    /**
     * Get current user (authenticated)
     * C#: [Authorize] public IActionResult GetCurrentUser()
     */
    @GetMapping("/me")
    public ResponseEntity<String> getCurrentUser() {
        return ResponseEntity.ok("Current user information");
        // C#: var user = User.Identity.Name; return Ok(user);
    }
    
    /**
     * Create user with validation
     * C#: [HttpPost] public IActionResult Create([FromBody] User user)
     */
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        // C#: if (!ModelState.IsValid) return BadRequest(ModelState);
        // @Valid automatically validates the request body
        return ResponseEntity.ok(user);
    }
    
    /**
     * Admin only endpoint
     * C#: [Authorize(Roles = "Admin")] public IActionResult AdminOnly()
     */
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")  // C#: [Authorize(Roles = "Admin")]
    public ResponseEntity<String> adminOnly() {
        return ResponseEntity.ok("Admin only endpoint");
    }
}

