# Day 3: Spring Framework Fundamentals

## Goal
Understand Spring's dependency injection and IoC container.

## Topics Covered
- Inversion of Control (IoC) - similar to .NET DI container
- Dependency Injection - similar to constructor injection in .NET
- Spring Boot starters - similar to NuGet packages
- Application properties - similar to appsettings.json
- Spring annotations: @Component, @Service, @Repository, @Controller
- @Autowired vs constructor injection

## Running the Project

```bash
mvn spring-boot:run
```

Or:
```bash
mvn clean package
java -jar target/day3-spring-fundamentals-1.0.0.jar
```

## Key C# to Spring Boot Mappings

| C# | Spring Boot |
|---|---|
| `Program.cs` | `@SpringBootApplication` class |
| `WebApplication.CreateBuilder()` | `SpringApplication.run()` |
| `services.AddScoped<T>()` | `@Service`, `@Repository` annotations |
| `[Inject]` or constructor injection | `@Autowired` or constructor injection |
| `appsettings.json` | `application.properties` or `application.yml` |
| `IConfiguration` | `@Value` or `@ConfigurationProperties` |
| NuGet packages | Maven dependencies / Spring Boot Starters |

## Spring Annotations

- `@SpringBootApplication`: Main application class
- `@Service`: Service layer components
- `@Repository`: Data access layer components
- `@Component`: Generic Spring-managed component
- `@Autowired`: Dependency injection (prefer constructor injection)

