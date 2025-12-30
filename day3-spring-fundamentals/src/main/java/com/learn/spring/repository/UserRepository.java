package com.learn.spring.repository;

import org.springframework.stereotype.Repository;

/**
 * Repository class
 * 
 * C# Equivalent:
 * public interface IUserRepository {
 *     string GetUser();
 * }
 * public class UserRepository : IUserRepository {
 *     public string GetUser() { return "John Doe"; }
 * }
 */
@Repository  // C#: Registered in DI container as IUserRepository -> UserRepository
public class UserRepository {
    
    public String getUser() {
        return "John Doe";
        // C#: return "John Doe";
    }
}

