package com.learn.rest.service;

import com.learn.rest.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * User service layer
 * 
 * C# Equivalent:
 * public interface IUserService {
 *     List<User> GetAll();
 *     User GetById(long id);
 *     User Create(User user);
 * }
 * public class UserService : IUserService { ... }
 */
@Service
public class UserService {
    
    // In-memory storage for demo (C#: private readonly List<User> _users = new List<User>();)
    private final List<User> users = new ArrayList<>();
    private Long nextId = 1L;
    
    public UserService() {
        // Initialize with sample data
        users.add(new User(1L, "John Doe", "john@example.com"));
        users.add(new User(2L, "Jane Smith", "jane@example.com"));
        nextId = 3L;
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users);  // C#: return _users.ToList();
    }
    
    public User getUserById(Long id) {
        return users.stream()
            .filter(user -> user.getId().equals(id))
            .findFirst()
            .orElse(null);  // C#: return _users.FirstOrDefault(u => u.Id == id);
    }
    
    public User createUser(User user) {
        user.setId(nextId++);
        users.add(user);
        return user;  // C#: _users.Add(user); return user;
    }
    
    public User updateUser(Long id, User user) {
        User existingUser = getUserById(id);
        if (existingUser != null) {
            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());
            return existingUser;  // C#: existingUser.Name = user.Name; existingUser.Email = user.Email; return existingUser;
        }
        return null;
    }
    
    public boolean deleteUser(Long id) {
        return users.removeIf(user -> user.getId().equals(id));  // C#: var user = _users.FirstOrDefault(u => u.Id == id); return _users.Remove(user);
    }
    
    public List<User> searchUsers(String name) {
        return users.stream()
            .filter(user -> user.getName().toLowerCase().contains(name.toLowerCase()))
            .collect(Collectors.toList());  // C#: return _users.Where(u => u.Name.Contains(name, StringComparison.OrdinalIgnoreCase)).ToList();
    }
}

