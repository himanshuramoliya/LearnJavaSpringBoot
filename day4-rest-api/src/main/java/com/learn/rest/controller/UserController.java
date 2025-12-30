package com.learn.rest.controller;

import com.learn.rest.model.User;
import com.learn.rest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for User operations
 * 
 * C# Equivalent:
 * [ApiController]
 * [Route("api/[controller]")]
 * public class UserController : ControllerBase {
 *     private readonly IUserService _userService;
 *     
 *     public UserController(IUserService userService) {
 *         _userService = userService;
 *     }
 *     
 *     [HttpGet]
 *     public ActionResult<List<User>> GetAll() { ... }
 * }
 */
@RestController  // C#: [ApiController] - combines @Controller and @ResponseBody
@RequestMapping("/api/users")  // C#: [Route("api/[controller]")]
public class UserController {
    
    private final UserService userService;  // C#: private readonly IUserService _userService;
    
    @Autowired  // Optional if only one constructor
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    /**
     * GET /api/users
     * C#: [HttpGet] public ActionResult<List<User>> GetAll()
     */
    @GetMapping  // C#: [HttpGet]
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);  // C#: return Ok(users);
    }
    
    /**
     * GET /api/users/{id}
     * C#: [HttpGet("{id}")] public ActionResult<User> GetById(int id)
     */
    @GetMapping("/{id}")  // C#: [HttpGet("{id}")]
    public ResponseEntity<User> getUserById(@PathVariable Long id) {  // C#: [FromRoute] int id
        User user = userService.getUserById(id);
        if (user != null) {
            return ResponseEntity.ok(user);  // C#: return Ok(user);
        }
        return ResponseEntity.notFound().build();  // C#: return NotFound();
    }
    
    /**
     * POST /api/users
     * C#: [HttpPost] public ActionResult<User> Create([FromBody] User user)
     */
    @PostMapping  // C#: [HttpPost]
    public ResponseEntity<User> createUser(@RequestBody User user) {  // C#: [FromBody] User user
        User createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);  // C#: return CreatedAtAction(nameof(GetById), new { id = createdUser.Id }, createdUser);
    }
    
    /**
     * PUT /api/users/{id}
     * C#: [HttpPut("{id}")] public ActionResult<User> Update(int id, [FromBody] User user)
     */
    @PutMapping("/{id}")  // C#: [HttpPut("{id}")]
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        if (updatedUser != null) {
            return ResponseEntity.ok(updatedUser);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * DELETE /api/users/{id}
     * C#: [HttpDelete("{id}")] public ActionResult Delete(int id)
     */
    @DeleteMapping("/{id}")  // C#: [HttpDelete("{id}")]
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ResponseEntity.noContent().build();  // C#: return NoContent();
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * GET /api/users/search?name=John
     * C#: [HttpGet("search")] public ActionResult<List<User>> Search([FromQuery] string name)
     */
    @GetMapping("/search")  // C#: [HttpGet("search")]
    public ResponseEntity<List<User>> searchUsers(@RequestParam String name) {  // C#: [FromQuery] string name
        List<User> users = userService.searchUsers(name);
        return ResponseEntity.ok(users);
    }
}

