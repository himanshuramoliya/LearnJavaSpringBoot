# Java Spring Boot Learning Projects

A comprehensive 7-day learning plan for transitioning from .NET C# to Java Spring Boot, with independent projects for each day.

## 📚 Overview

This repository contains 7 independent projects, each targeting specific learning goals with detailed C# comparisons in code comments. Perfect for developers with C# experience who want to learn Spring Boot.

## 🗂️ Project Structure

```
LearnJavaSpringBoot/
├── day1-java-basics/              # Java syntax, collections, exception handling
├── day2-java-oop/                 # Interfaces, generics, lambdas, streams, Optional
├── day3-spring-fundamentals/      # Dependency injection, IoC, Spring Boot basics
├── day4-rest-api/                 # REST APIs, controllers, request/response handling
├── day5-jpa-data-access/          # Spring Data JPA, entities, repositories
├── day6-security-testing/          # Security, validation, testing (JUnit, Mockito)
├── day7-complete-project/         # Complete Task API combining all concepts
├── REQUIREMENTS.md                # IDE setup and requirements guide
└── README.md                      # This file
```

## 🚀 Quick Start

### Prerequisites

1. **Java JDK 17** (or Java 21 LTS)
   - Download from: https://adoptium.net/
   - Verify: `java -version`

2. **Maven 3.9+**
   - Download from: https://maven.apache.org/download.cgi
   - Verify: `mvn -version`
   - Or use IDE's bundled version

3. **IDE** (Choose one)
   - **IntelliJ IDEA Community Edition** (Recommended) - https://www.jetbrains.com/idea/download/
   - **Eclipse IDE** - https://www.eclipse.org/downloads/
   - **VS Code** - https://code.visualstudio.com/ (with Java extensions)

📖 **See [REQUIREMENTS.md](REQUIREMENTS.md) for detailed setup instructions**

### Running a Project

Each project is independent. Navigate to any project folder and run:

```bash
cd day1-java-basics
mvn compile
mvn exec:java -Dexec.mainClass="com.learn.basics.JavaBasicsDemo"
```

For Spring Boot projects (Day 3-7):

```bash
cd day3-spring-fundamentals
mvn spring-boot:run
```

## 📅 Daily Learning Path

### Day 1: Java Basics & Setup
**Goal**: Get comfortable with Java syntax and tooling

- Java vs C# syntax differences
- Collections Framework (List, Set, Map)
- Exception handling
- Package system

**Run**: `cd day1-java-basics && mvn compile && mvn exec:java -Dexec.mainClass="com.learn.basics.JavaBasicsDemo"`

### Day 2: Java OOP & Advanced Features
**Goal**: Understand Java-specific OOP concepts

- Interfaces vs Abstract Classes
- Generics
- Lambda expressions
- Streams API (similar to LINQ)
- Optional class (null safety)
- Annotations

**Run**: `cd day2-java-oop && mvn compile && mvn exec:java -Dexec.mainClass="com.learn.oop.OOPDemo"`

### Day 3: Spring Framework Fundamentals
**Goal**: Understand Spring's dependency injection and IoC container

- Inversion of Control (IoC)
- Dependency Injection
- Spring Boot starters
- Application properties
- Spring annotations (@Service, @Repository, @Component)

**Run**: `cd day3-spring-fundamentals && mvn spring-boot:run`

### Day 4: Building REST APIs
**Goal**: Build RESTful APIs similar to ASP.NET Core Web API

- Spring MVC
- @RestController, @GetMapping, @PostMapping, etc.
- Request/Response handling
- @RequestBody, @PathVariable, @RequestParam
- Exception handling

**Run**: `cd day4-rest-api && mvn spring-boot:run`
**API**: http://localhost:8080/api/users

### Day 5: Data Access with Spring Data JPA
**Goal**: Work with databases using JPA (similar to Entity Framework)

- JPA entities and annotations
- Spring Data JPA repositories
- Custom query methods
- Relationships (@OneToMany, @ManyToOne)
- H2 in-memory database

**Run**: `cd day5-jpa-data-access && mvn spring-boot:run`
**API**: http://localhost:8080/api/products
**H2 Console**: http://localhost:8080/h2-console

### Day 6: Security, Testing & Best Practices
**Goal**: Add security, learn testing, and implement validation

- Spring Security basics
- Basic authentication
- JUnit 5 and Mockito testing
- Bean Validation
- Spring Boot Actuator

**Run**: `cd day6-security-testing && mvn spring-boot:run`
**Test**: `mvn test`

### Day 7: Complete Project
**Goal**: Build a complete Task API combining all concepts

- Full REST API with CRUD operations
- Database persistence
- Security
- Validation
- Exception handling
- Unit tests
- API Documentation (Swagger)

**Run**: `cd day7-complete-project && mvn spring-boot:run`
**API**: http://localhost:8080/api/tasks
**Swagger**: http://localhost:8080/swagger-ui.html

## 🔄 C# to Spring Boot Quick Reference

| C# Concept | Spring Boot Equivalent |
|------------|----------------------|
| `ASP.NET Core Web API` | `Spring Boot REST Controller` |
| `Dependency Injection` | `Spring IoC Container` |
| `Entity Framework Core` | `Spring Data JPA` |
| `appsettings.json` | `application.properties/yml` |
| `[HttpGet]`, `[HttpPost]` | `@GetMapping`, `@PostMapping` |
| `[FromBody]` | `@RequestBody` |
| `[FromRoute]` | `@PathVariable` |
| `[FromQuery]` | `@RequestParam` |
| `xUnit/NUnit` | `JUnit 5` |
| `Moq` | `Mockito` |
| `Swashbuckle` | `Springdoc OpenAPI` |
| `[Authorize]` | `@PreAuthorize` or security config |
| `[Required]` | `@NotBlank` or `@NotNull` |
| `LINQ` | `Streams API` |
| `string?` nullable | `Optional<String>` |

## 📖 Learning Tips

1. **Read the Comments**: Each project has extensive comments comparing C# equivalents
2. **Run the Code**: Don't just read - execute and experiment
3. **Compare Concepts**: Use the comparison tables in each README
4. **Build on Previous Days**: Each day builds on previous concepts
5. **Experiment**: Modify the code, break things, fix them

## 🛠️ IDE Setup

### IntelliJ IDEA (Recommended)
1. Download Community Edition (free)
2. File → Open → Select project folder
3. IntelliJ auto-detects Maven projects
4. Right-click `*Application.java` → Run

### Eclipse
1. File → Import → Maven → Existing Maven Projects
2. Select project folder
3. Right-click `*Application.java` → Run As → Spring Boot App

### VS Code
1. Install "Extension Pack for Java"
2. Install "Spring Boot Extension Pack"
3. Open project folder
4. Use integrated terminal: `mvn spring-boot:run`

## 📚 Additional Resources

- [Spring Boot Official Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- [Maven Getting Started Guide](https://maven.apache.org/guides/getting-started/)

## 🎯 Assessment Checklist

By the end of the 7 days, you should be able to:

- [ ] Write basic Java programs using collections and OOP
- [ ] Create a Spring Boot application from scratch
- [ ] Build REST APIs with proper request/response handling
- [ ] Implement database operations using JPA
- [ ] Use dependency injection effectively
- [ ] Write basic unit tests with JUnit and Mockito
- [ ] Understand Spring Boot configuration
- [ ] Add security to your APIs
- [ ] Implement validation
- [ ] Build a complete project combining all concepts

## 🤝 Contributing

Feel free to improve these projects or add more examples. This is a learning resource!

## 📝 License

This is an educational project. Feel free to use and modify as needed.

---

**Happy Learning! 🚀**

Start with Day 1 and work through each project sequentially. Each project builds on the previous one, so it's recommended to follow the order.

