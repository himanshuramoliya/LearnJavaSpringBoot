# Day 6: Security, Testing & Best Practices

## Goal
Add security, learn testing approaches, and implement validation.

## Topics Covered
- Spring Security basics (similar to ASP.NET Core Identity/Authentication)
- Basic authentication
- Testing with JUnit 5 and Mockito (similar to xUnit/NUnit and Moq)
- Unit tests and integration tests
- Validation with Bean Validation (similar to Data Annotations)
- Spring Boot Actuator (monitoring - similar to health checks)

## Running the Project

```bash
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080`

## Testing

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=UserServiceTest
```

## API Endpoints

### Public (No authentication)
- `GET /api/public/hello` - Public endpoint

### Protected (Requires authentication)
- `GET /api/users/me` - Get current user
- `POST /api/users` - Create user (with validation)
- `GET /api/users/admin` - Admin only endpoint

### Actuator (Monitoring)
- `GET /actuator/health` - Health check

## Authentication

Use Basic Authentication:
- Username: `user`, Password: `password` (USER role)
- Username: `admin`, Password: `admin` (ADMIN role)

Example with curl:
```bash
curl -u user:password http://localhost:8080/api/users/me
```

## Key C# to Spring Boot Mappings

| C# | Spring Boot |
|---|---|
| `[Authorize]` | `@PreAuthorize` or default security |
| `[AllowAnonymous]` | `.permitAll()` in security config |
| `[Authorize(Roles = "Admin")]` | `@PreAuthorize("hasRole('ADMIN')")` |
| `IPasswordHasher<T>` | `PasswordEncoder` (BCrypt) |
| `[Required]` | `@NotBlank` or `@NotNull` |
| `[EmailAddress]` | `@Email` |
| `[StringLength(50)]` | `@Size(min = 1, max = 50)` |
| `ModelState.IsValid` | `@Valid` annotation |
| xUnit/NUnit | JUnit 5 |
| Moq | Mockito |
| `[Fact]` / `[Test]` | `@Test` |
| `Assert.Equal()` | `assertEquals()` |
| `mock.Setup()` | `when().thenReturn()` |
| Health checks | Spring Boot Actuator |

