# Day 2: Java OOP & Advanced Features

## Goal
Understand Java-specific OOP concepts and advanced features.

## Topics Covered
- Interfaces vs Abstract Classes
- Generics
- Lambda expressions
- Streams API (similar to LINQ)
- Optional class (null safety)
- Annotations (similar to C# attributes)

## Running the Project

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.learn.oop.OOPDemo"
```

## Key C# to Java Mappings

| C# | Java |
|---|---|
| `interface IShape` | `interface Shape` |
| `class Circle : IShape` | `class Circle implements Shape` |
| `abstract class Shape` | `abstract class Shape` |
| `class Box<T>` | `class Box<T>` |
| `Func<int, int>` | `Function<Integer, Integer>` |
| `Action` | `Runnable` or `Consumer` |
| `x => x * 2` | `x -> x * 2` |
| LINQ `.Where()`, `.Select()` | Streams `.filter()`, `.map()` |
| `string?` nullable | `Optional<String>` |
| `name ?? "Default"` | `optional.orElse("Default")` |
| `[Obsolete]` | `@Deprecated` |
| `override` keyword | `@Override` annotation |

