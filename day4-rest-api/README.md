# Day 4: Building REST APIs with Spring Boot

## Goal
Build RESTful APIs similar to ASP.NET Core Web API.

## Topics Covered
- Spring MVC (similar to ASP.NET Core MVC)
- @RestController vs @Controller
- Request mapping annotations (@GetMapping, @PostMapping, etc.)
- Request/Response handling
- @RequestBody, @PathVariable, @RequestParam
- ResponseEntity for HTTP responses
- Exception handling with @ControllerAdvice

## Running the Project

```bash
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080`

## API Endpoints

- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user
- `GET /api/users/search?name=John` - Search users by name

## Testing with curl

```bash
# Get all users
curl http://localhost:8080/api/users

# Get user by ID
curl http://localhost:8080/api/users/1

# Create user
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"New User","email":"newuser@example.com"}'

# Update user
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated Name","email":"updated@example.com"}'

# Delete user
curl -X DELETE http://localhost:8080/api/users/1

# Search users
curl http://localhost:8080/api/users/search?name=John
```

## Key C# to Spring Boot Mappings

| C# | Spring Boot |
|---|---|
| `[ApiController]` | `@RestController` |
| `[Route("api/[controller]")]` | `@RequestMapping("/api/users")` |
| `[HttpGet]` | `@GetMapping` |
| `[HttpPost]` | `@PostMapping` |
| `[HttpPut]` | `@PutMapping` |
| `[HttpDelete]` | `@DeleteMapping` |
| `[FromBody]` | `@RequestBody` |
| `[FromRoute]` | `@PathVariable` |
| `[FromQuery]` | `@RequestParam` |
| `Ok(result)` | `ResponseEntity.ok(result)` |
| `NotFound()` | `ResponseEntity.notFound().build()` |
| `CreatedAtAction(...)` | `ResponseEntity.status(HttpStatus.CREATED).body(...)` |
| Global exception filter | `@ControllerAdvice` |

