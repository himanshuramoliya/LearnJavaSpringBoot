package com.learn.oop;

import java.util.*;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.function.Function;

/**
 * Day 2: Java OOP & Advanced Features
 * 
 * Demonstrates interfaces, generics, lambdas, streams, and Optional
 * with C# comparisons
 */
public class OOPDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Day 2: Java OOP & Advanced Features ===\n");
        
        demonstrateInterfaces();
        demonstrateGenerics();
        demonstrateLambdas();
        demonstrateStreams();
        demonstrateOptional();
        demonstrateAnnotations();
    }
    
    /**
     * Demonstrates interfaces and abstract classes
     * 
     * C# Equivalent:
     * public interface IShape { double CalculateArea(); }
     * public abstract class Shape : IShape { ... }
     */
    public static void demonstrateInterfaces() {
        System.out.println("--- Interfaces & Abstract Classes ---");
        
        // Interface implementation (C#: class Circle : IShape)
        Shape circle = new Circle(5.0);
        System.out.println("Circle area: " + circle.calculateArea());
        
        Shape rectangle = new Rectangle(4.0, 6.0);
        System.out.println("Rectangle area: " + rectangle.calculateArea());
    }
    
    /**
     * Demonstrates generics
     * 
     * C# Equivalent: Same concept, similar syntax
     * public class Box<T> { public T Item { get; set; } }
     */
    public static void demonstrateGenerics() {
        System.out.println("\n--- Generics ---");
        
        // Generic class (C#: public class Box<T>)
        Box<String> stringBox = new Box<>();  // C#: var stringBox = new Box<string>();
        stringBox.setItem("Hello");           // C#: stringBox.Item = "Hello";
        System.out.println("String box: " + stringBox.getItem());
        
        Box<Integer> intBox = new Box<>();    // C#: var intBox = new Box<int>();
        intBox.setItem(42);
        System.out.println("Int box: " + intBox.getItem());
    }
    
    /**
     * Demonstrates lambda expressions
     * 
     * C# Equivalent:
     * Func<int, int> square = x => x * x;
     * Action<string> print = s => Console.WriteLine(s);
     */
    public static void demonstrateLambdas() {
        System.out.println("\n--- Lambda Expressions ---");
        
        // Lambda for functional interface (C#: Func<int, int> square = x => x * x;)
        Function<Integer, Integer> square = x -> x * x;  // C#: Func<int, int> square = x => x * x;
        System.out.println("Square of 5: " + square.apply(5));  // C#: square(5)
        
        // Predicate (C#: Func<int, bool> isEven = x => x % 2 == 0;)
        Predicate<Integer> isEven = x -> x % 2 == 0;  // C#: Func<int, bool> isEven = x => x % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));  // C#: isEven(4)
        
        // Runnable (C#: Action action = () => Console.WriteLine("Hello");)
        Runnable greet = () -> System.out.println("Hello from lambda!");  // C#: Action greet = () => Console.WriteLine("Hello");
        greet.run();  // C#: greet();
    }
    
    /**
     * Demonstrates Streams API (similar to LINQ in C#)
     * 
     * C# Equivalent:
     * var result = numbers.Where(x => x > 5).Select(x => x * 2).ToList();
     */
    public static void demonstrateStreams() {
        System.out.println("\n--- Streams API (Similar to LINQ) ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Filter and map (C#: numbers.Where(x => x > 5).Select(x => x * 2).ToList())
        List<Integer> result = numbers.stream()
            .filter(x -> x > 5)           // C#: .Where(x => x > 5)
            .map(x -> x * 2)              // C#: .Select(x => x * 2)
            .collect(Collectors.toList()); // C#: .ToList()
        
        System.out.println("Filtered and doubled: " + result);
        
        // Sum (C#: numbers.Sum())
        int sum = numbers.stream()
            .mapToInt(Integer::intValue)  // C#: numbers.Sum()
            .sum();
        System.out.println("Sum: " + sum);
        
        // Find first (C#: numbers.FirstOrDefault(x => x > 5))
        Optional<Integer> first = numbers.stream()
            .filter(x -> x > 5)
            .findFirst();
        first.ifPresent(value -> System.out.println("First > 5: " + value));
    }
    
    /**
     * Demonstrates Optional for null safety
     * 
     * C# Equivalent: Nullable<T> or null-conditional operators (?.)
     * Java Optional is more explicit about null handling
     */
    public static void demonstrateOptional() {
        System.out.println("\n--- Optional (Null Safety) ---");
        
        // Optional with value (C#: string? name = "John";)
        Optional<String> name = Optional.of("John");  // C#: string? name = "John";
        name.ifPresent(n -> System.out.println("Name: " + n));  // C#: if (name != null) Console.WriteLine($"Name: {name}");
        
        // Optional empty (C#: string? name = null;)
        Optional<String> empty = Optional.empty();  // C#: string? name = null;
        String result = empty.orElse("Default");    // C#: string result = name ?? "Default";
        System.out.println("Empty optional default: " + result);
        
        // Optional with nullable (C#: string? name = GetName();)
        String nullableValue = null;
        Optional<String> optional = Optional.ofNullable(nullableValue);  // C#: string? name = GetName();
        System.out.println("Nullable optional: " + optional.orElse("No value"));
    }
    
    /**
     * Demonstrates annotations (similar to C# attributes)
     * 
     * C# Equivalent: [Obsolete], [Serializable], [Authorize], etc.
     */
    public static void demonstrateAnnotations() {
        System.out.println("\n--- Annotations (Similar to C# Attributes) ---");
        
        // Using @Deprecated annotation (C#: [Obsolete])
        OldClass oldClass = new OldClass();
        oldClass.oldMethod();  // IDE will warn about deprecated method
    }
}

/**
 * Interface (C#: public interface IShape)
 */
interface Shape {
    double calculateArea();  // C#: double CalculateArea();
}

/**
 * Abstract class (C#: public abstract class Shape : IShape)
 */
abstract class AbstractShape implements Shape {
    // Can have fields and implemented methods (C#: same)
    protected String color;  // C#: protected string Color;
    
    public AbstractShape(String color) {
        this.color = color;
    }
    
    // Abstract method (C#: public abstract double CalculateArea();)
    // Must be implemented by subclasses
}

/**
 * Concrete implementation (C#: public class Circle : Shape)
 */
class Circle extends AbstractShape {
    private double radius;  // C#: private double Radius;
    
    public Circle(double radius) {
        super("Red");  // C#: base("Red")
        this.radius = radius;
    }
    
    @Override  // C#: override keyword
    public double calculateArea() {
        return Math.PI * radius * radius;  // C#: return Math.PI * Radius * Radius;
    }
}

class Rectangle extends AbstractShape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        super("Blue");
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double calculateArea() {
        return width * height;
    }
}

/**
 * Generic class (C#: public class Box<T>)
 */
class Box<T> {
    private T item;  // C#: public T Item { get; set; }
    
    public void setItem(T item) {  // C#: setter handled by property
        this.item = item;
    }
    
    public T getItem() {  // C#: getter handled by property
        return item;
    }
}

/**
 * Class with deprecated method (C#: [Obsolete] attribute)
 */
class OldClass {
    @Deprecated  // C#: [Obsolete]
    public void oldMethod() {
        System.out.println("This method is deprecated");
    }
    
    public void newMethod() {
        System.out.println("Use this method instead");
    }
}

