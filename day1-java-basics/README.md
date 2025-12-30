# Day 1: Java Basics & Setup

## Goal
Get comfortable with Java syntax and tooling, understanding differences from C#.

## Topics Covered
- Java vs C# syntax differences
- Package system vs namespaces
- Access modifiers
- Exception handling (checked vs unchecked)
- Java Collections Framework

## Running the Project

### Prerequisites
- Java JDK 17 or higher
- Maven 3.6+

### Compile and Run
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.learn.basics.JavaBasicsDemo"
```

Or compile manually:
```bash
javac -d target/classes src/main/java/com/learn/basics/*.java
java -cp target/classes com.learn.basics.JavaBasicsDemo
```

## Key C# to Java Mappings

| C# | Java |
|---|---|
| `namespace` | `package` |
| `using` | `import` |
| `List<T>` | `ArrayList<T>` or `List<T>` |
| `HashSet<T>` | `HashSet<T>` |
| `Dictionary<TKey, TValue>` | `HashMap<TKey, TValue>` |
| `foreach` | `for (Type item : collection)` |
| `const` / `readonly` | `final` |
| `bool` | `boolean` |
| `string` | `String` |
| Properties `{ get; set; }` | Getters/Setters methods |
| `$"..."` string interpolation | String concatenation or `String.format()` |

