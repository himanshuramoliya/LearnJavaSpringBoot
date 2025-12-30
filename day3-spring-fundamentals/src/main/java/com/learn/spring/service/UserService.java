package com.learn.spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class demonstrating dependency injection
 * 
 * C# Equivalent:
 * public class UserService {
 *     private readonly IUserRepository _userRepository;
 *     
 *     public UserService(IUserRepository userRepository) {
 *         _userRepository = userRepository;
 *     }
 * }
 */
@Service  // C#: [Service] or registered in DI container
public class UserService {
    
    // Field injection (not recommended, but shown for comparison)
    // C#: [Inject] private IUserRepository _userRepository;
    @Autowired  // C#: [Inject] or constructor injection (preferred)
    private UserRepository userRepository;
    
    // Constructor injection (RECOMMENDED - same as C# best practice)
    // C#: public UserService(IUserRepository userRepository) { ... }
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public void displayUser() {
        String user = userRepository.getUser();
        System.out.println("User from repository: " + user);
        // C#: var user = _userRepository.GetUser();
        //     Console.WriteLine($"User from repository: {user}");
    }
}

