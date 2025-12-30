# Day 7: Complete Task API Project

## Goal
Build a complete project combining all learned concepts.

## Features
- ✅ RESTful API endpoints
- ✅ Database integration (Spring Data JPA)
- ✅ Service layer architecture
- ✅ Exception handling
- ✅ Validation
- ✅ Security (Basic Authentication)
- ✅ Unit tests
- ✅ API Documentation (Swagger/OpenAPI)

## Running the Project

```bash
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080`
Swagger UI: `http://localhost:8080/swagger-ui.html`
H2 Console: `http://localhost:8080/h2-console`

## API Endpoints

- `GET /api/tasks` - Get all tasks (optional: `?completed=true/false`)
- `GET /api/tasks/{id}` - Get task by ID
- `POST /api/tasks` - Create new task
- `PUT /api/tasks/{id}` - Update task
- `DELETE /api/tasks/{id}` - Delete task
- `GET /api/tasks/search?title=Learn` - Search tasks

## Authentication

Use Basic Authentication:
- Username: `user`
- Password: `password`

Example:
```bash
curl -u user:password http://localhost:8080/api/tasks
```

## Testing

```bash
mvn test
```

## Project Structure

```
src/
├── main/
│   ├── java/com/learn/taskapi/
│   │   ├── entity/          # JPA entities
│   │   ├── repository/      # Data access layer
│   │   ├── service/         # Business logic
│   │   ├── controller/      # REST endpoints
│   │   ├── exception/       # Exception handling
│   │   └── config/          # Configuration
│   └── resources/
│       ├── application.properties
│       └── data.sql         # Seed data
└── test/
    └── java/                # Unit tests
```

## Technologies Used

- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- H2 Database
- Springdoc OpenAPI (Swagger)
- JUnit 5
- Mockito

