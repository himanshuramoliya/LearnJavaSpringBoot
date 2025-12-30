package com.learn.basics;

import java.util.*;

/**
 * Day 1: Java Basics & Setup
 * 
 * This class demonstrates Java fundamentals with C# comparisons
 * 
 * C# Equivalent: Similar to a C# class with static methods
 */
public class JavaBasicsDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Day 1: Java Basics Demo ===");
        
        demonstrateSyntax();
        demonstrateCollections();
        demonstrateExceptionHandling();
    }
    
    /**
     * Demonstrates Java syntax differences from C#
     * 
     * C# Equivalent:
     * public static void DemonstrateSyntax() { ... }
     */
    public static void demonstrateSyntax() {
        System.out.println("\n--- Syntax Differences ---");
        
        // Java uses 'final' for constants (C# uses 'const' or 'readonly')
        final int MAX_SIZE = 100;  // C#: const int MaxSize = 100;
        
        // Java primitive types (C# has similar types)
        int number = 42;           // C#: int number = 42;
        double price = 19.99;      // C#: double price = 19.99;
        boolean isActive = true;   // C#: bool isActive = true;
        char grade = 'A';          // C#: char grade = 'A';
        
        // Java String is a class (C#: string is a keyword but also a class)
        String name = "Java";      // C#: string name = "C#";
        
        // Java uses 'new' keyword (same as C#)
        String greeting = new String("Hello");
        
        System.out.println("Number: " + number);
        System.out.println("Name: " + name);
    }
    
    /**
     * Demonstrates Java Collections Framework
     * 
     * C# Equivalent:
     * - List<T> -> ArrayList/List
     * - HashSet<T> -> HashSet
     * - Dictionary<TKey, TValue> -> HashMap
     */
    public static void demonstrateCollections() {
        System.out.println("\n--- Collections Framework ---");
        
        // List (C#: List<T>)
        List<String> names = new ArrayList<>();  // C#: var names = new List<string>();
        names.add("Alice");                       // C#: names.Add("Alice");
        names.add("Bob");
        names.add("Charlie");
        
        // Enhanced for loop (C#: foreach)
        for (String name : names) {              // C#: foreach (var name in names)
            System.out.println("Name: " + name);
        }
        
        // Set (C#: HashSet<T>)
        Set<Integer> numbers = new HashSet<>();  // C#: var numbers = new HashSet<int>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(1);  // Duplicate, won't be added
        
        System.out.println("Set size: " + numbers.size());  // C#: numbers.Count
        
        // Map (C#: Dictionary<TKey, TValue>)
        Map<String, Integer> ages = new HashMap<>();  // C#: var ages = new Dictionary<string, int>();
        ages.put("Alice", 25);                        // C#: ages["Alice"] = 25; or ages.Add("Alice", 25);
        ages.put("Bob", 30);
        
        // Get value from map
        Integer aliceAge = ages.get("Alice");         // C#: int aliceAge = ages["Alice"];
        System.out.println("Alice's age: " + aliceAge);
        
        // Iterate over map (C#: foreach (var kvp in ages))
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
    
    /**
     * Demonstrates exception handling
     * 
     * C# Equivalent:
     * try { ... } catch (Exception ex) { ... } finally { ... }
     * 
     * Note: Java has checked exceptions (must be declared or caught)
     * C# doesn't have checked exceptions
     */
    public static void demonstrateExceptionHandling() {
        System.out.println("\n--- Exception Handling ---");
        
        try {
            int[] numbers = {1, 2, 3};
            int value = numbers[5];  // ArrayIndexOutOfBoundsException
            // C#: Would throw IndexOutOfRangeException
        } catch (ArrayIndexOutOfBoundsException e) {  // C#: catch (IndexOutOfRangeException ex)
            System.out.println("Array index out of bounds: " + e.getMessage());
            // C#: Console.WriteLine($"Array index out of bounds: {ex.Message}");
        } catch (Exception e) {  // C#: catch (Exception ex)
            System.out.println("General exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
            // C#: Same - finally block always executes
        }
    }
}

/**
 * Example class converted from C# to Java
 * 
 * C# Original:
 * public class Person
 * {
 *     public string Name { get; set; }
 *     public int Age { get; set; }
 *     
 *     public Person(string name, int age)
 *     {
 *         Name = name;
 *         Age = age;
 *     }
 *     
 *     public string GetInfo()
 *     {
 *         return $"{Name} is {Age} years old";
 *     }
 * }
 */
class Person {
    // Java uses private fields with getters/setters (C#: auto-properties)
    private String name;  // C#: public string Name { get; set; }
    private int age;      // C#: public int Age { get; set; }
    
    // Constructor (same concept as C#)
    public Person(String name, int age) {
        this.name = name;  // 'this' keyword (C#: same)
        this.age = age;
    }
    
    // Getters and setters (C#: auto-properties handle this)
    public String getName() {  // C#: public string Name { get; set; }
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    // Method (C#: public string GetInfo() { return $"{Name} is {Age} years old"; })
    public String getInfo() {
        // String concatenation (C#: string interpolation with $"{...}")
        return name + " is " + age + " years old";
    }
}

