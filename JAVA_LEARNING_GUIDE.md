# Java Learning Guide - Todo REST API Project

Welcome! This project is designed to help you learn Java and Spring Boot through a real-world application. I've built a complete **Todo REST API** with comprehensive examples and best practices.

## 🎯 What You'll Learn

### Core Java Concepts
1. **Object-Oriented Programming (OOP)**
   - Classes and Objects
   - Encapsulation (private fields, getters/setters)
   - Inheritance (extending classes and interfaces)
   - Interfaces and Abstract classes

2. **Java Language Features**
   - Annotations (@Entity, @Service, @RestController, etc.)
   - Generics (List<T>, Optional<T>)
   - Lambda Expressions and Method References
   - Stream API (modern functional programming)
   - Records (Java 14+)
   - Optional handling

3. **Exception Handling**
   - Try-catch blocks
   - Custom exceptions
   - Exception hierarchy

### Spring Boot Concepts
1. **Dependency Injection**
   - Constructor injection (recommended)
   - @Autowired vs Constructor injection
   - IoC (Inversion of Control) container

2. **Layered Architecture**
   - Controller Layer (REST endpoints)
   - Service Layer (business logic)
   - Repository Layer (data access)
   - Model/Entity (data structure)

3. **REST API Design**
   - HTTP methods (GET, POST, PUT, DELETE)
   - Path variables and query parameters
   - Request/Response bodies
   - HTTP status codes
   - JSON serialization/deserialization

4. **Data Persistence**
   - JPA (Java Persistence API)
   - Hibernate ORM
   - Repository pattern
   - Database relationships
   - Transactions

5. **Testing**
   - Unit testing with JUnit 5
   - Mocking with Mockito
   - Integration testing with MockMvc
   - Test organization and best practices

## 📁 Project Structure

```
backend/src/main/java/com/shen/todo/
├── controller/
│   ├── HelloController.java      # Simple example controller
│   └── TodoController.java       # Full REST API controller
├── service/
│   └── TodoService.java          # Business logic layer
├── repository/
│   └── TodoRepository.java       # Data access layer
├── model/
│   └── Todo.java                 # Entity/Database model
├── dto/
│   ├── TodoRequest.java          # Request DTO
│   └── TodoResponse.java         # Response DTO
├── exception/
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java
└── TodoApplication.java          # Main application class
```

## 🚀 Getting Started

### Prerequisites
1. **Java 17** (check with `java -version`)
2. **PostgreSQL** database running locally
3. **Gradle** (included via wrapper)

### Setup Database
1. Install PostgreSQL
2. Create database:
   ```sql
   CREATE DATABASE tododb;
   ```
3. Update credentials in `application.properties` if needed

### Run the Application
```bash
cd backend
./gradlew bootRun
```

The API will be available at: `http://localhost:8080`

### Run Tests
```bash
./gradlew test
```

## 📚 API Endpoints

### Create a Todo
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Java",
    "description": "Study Spring Boot and REST APIs",
    "completed": false
  }'
```

### Get All Todos
```bash
curl http://localhost:8080/api/todos
```

### Get Todo by ID
```bash
curl http://localhost:8080/api/todos/1
```

### Update Todo
```bash
curl -X PUT http://localhost:8080/api/todos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Java - Updated",
    "completed": true
  }'
```

### Delete Todo
```bash
curl -X DELETE http://localhost:8080/api/todos/1
```

### Get Todos by Status
```bash
# Get completed todos
curl http://localhost:8080/api/todos/status?completed=true

# Get pending todos
curl http://localhost:8080/api/todos/status?completed=false
```

### Search Todos
```bash
curl http://localhost:8080/api/todos/search?keyword=Java
```

### Get Statistics
```bash
curl http://localhost:8080/api/todos/stats
```

## 🔍 Learning Path

### Step 1: Understand the Entity (Model)
**File:** `model/Todo.java`

**Key Concepts:**
- `@Entity` - Marks class as JPA entity
- `@Table` - Specifies table name
- `@Id`, `@GeneratedValue` - Primary key configuration
- `@Column` - Column properties
- Lombok annotations (`@Data`, `@NoArgsConstructor`, etc.)

**Try:**
- Add a new field (e.g., `priority`, `dueDate`)
- Add custom constructor
- Understand how Lombok reduces boilerplate

### Step 2: Explore the Repository
**File:** `repository/TodoRepository.java`

**Key Concepts:**
- Interface extending `JpaRepository`
- Generic types `<Todo, Long>`
- Spring Data JPA query methods
- Method naming conventions

**Try:**
- Add a custom query method (e.g., `findByTitleStartingWith`)
- Use `@Query` annotation for custom SQL
- Count, exists, delete methods

### Step 3: Study the Service Layer
**File:** `service/TodoService.java`

**Key Concepts:**
- `@Service` annotation
- Constructor injection
- `@Transactional` for database transactions
- Stream API usage
- Optional handling
- Logging with SLF4J

**Try:**
- Add business validation logic
- Implement bulk operations
- Add caching with `@Cacheable`

### Step 4: Master the Controller
**File:** `controller/TodoController.java`

**Key Concepts:**
- `@RestController` and `@RequestMapping`
- HTTP method annotations (`@GetMapping`, `@PostMapping`, etc.)
- `@PathVariable` for URL parameters
- `@RequestParam` for query parameters
- `@RequestBody` for JSON payload
- `@Valid` for validation
- ResponseEntity for HTTP responses

**Try:**
- Add pagination support
- Implement sorting
- Add custom response headers

### Step 5: Handle Exceptions
**Files:** `exception/ResourceNotFoundException.java`, `GlobalExceptionHandler.java`

**Key Concepts:**
- Custom exceptions
- `@RestControllerAdvice` for global handling
- `@ExceptionHandler` for specific exceptions
- HTTP status codes

**Try:**
- Add more custom exceptions (e.g., `DuplicateTodoException`)
- Customize error response format
- Add validation error handling

### Step 6: Work with DTOs
**Files:** `dto/TodoRequest.java`, `dto/TodoResponse.java`

**Key Concepts:**
- DTO pattern (separates API from domain)
- Bean Validation (`@NotBlank`, `@Size`, etc.)
- Static factory methods
- Data mapping

**Try:**
- Add different DTOs for different use cases
- Implement MapStruct for automatic mapping
- Add custom validation annotations

### Step 7: Write Tests
**Files:** `test/.../TodoServiceTest.java`, `TodoControllerTest.java`

**Key Concepts:**
- JUnit 5 test framework
- Mockito for mocking
- `@WebMvcTest` for controller tests
- MockMvc for HTTP testing
- AAA pattern (Arrange, Act, Assert)

**Try:**
- Add more test cases
- Test edge cases and error scenarios
- Implement integration tests with real database

## 💡 Best Practices Demonstrated

1. **Layered Architecture** - Clear separation of concerns
2. **Dependency Injection** - Loose coupling via constructor injection
3. **DTO Pattern** - Separate API contracts from domain models
4. **Exception Handling** - Centralized error handling
5. **Validation** - Input validation at API boundary
6. **Logging** - Structured logging for debugging
7. **Testing** - Comprehensive unit and integration tests
8. **RESTful Design** - Proper HTTP methods and status codes
9. **Documentation** - Clear comments explaining concepts

## 🎓 Next Steps

### Beginner Level
1. ✅ Understand each layer's responsibility
2. ✅ Run the application and test all endpoints
3. ✅ Read through all code comments
4. ✅ Modify existing features (e.g., add new fields)

### Intermediate Level
1. Add pagination and sorting
2. Implement user authentication (Spring Security)
3. Add categories/tags for todos
4. Implement file upload (e.g., attach files to todos)
5. Add API documentation (Swagger/OpenAPI)
6. Implement caching (Spring Cache)

### Advanced Level
1. Implement microservices architecture
2. Add event-driven features (Spring Events)
3. Implement reactive programming (Spring WebFlux)
4. Add monitoring and metrics (Actuator, Micrometer)
5. Implement multi-tenancy
6. Add GraphQL API

## 📖 Recommended Learning Resources

### Official Documentation
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Java Documentation](https://docs.oracle.com/en/java/)

### Books
- "Spring Boot in Action" by Craig Walls
- "Effective Java" by Joshua Bloch
- "Clean Code" by Robert C. Martin

### Online Courses
- Spring Boot on Baeldung
- Java Programming on Oracle University
- Spring Framework on Udemy

### Practice
- LeetCode for Java algorithms
- Build more REST APIs
- Contribute to open source Java projects

## 🐛 Common Issues & Solutions

### Issue: Database connection failed
**Solution:** Ensure PostgreSQL is running and credentials in `application.properties` are correct.

### Issue: Port 8080 already in use
**Solution:** Change port in `application.properties`: `server.port=8081`

### Issue: Tests failing
**Solution:** Run `./gradlew clean test` to rebuild and run tests.

## 💪 Practice Exercises

1. **Add Priority Feature**
   - Add priority field (LOW, MEDIUM, HIGH)
   - Create enum for priority
   - Add filtering by priority

2. **Add User Feature**
   - Create User entity
   - Link todos to users (one-to-many)
   - Add user authentication

3. **Add Tags Feature**
   - Create Tag entity
   - Implement many-to-many relationship
   - Add tag filtering

4. **Add Due Date Feature**
   - Add dueDate field
   - Find overdue todos
   - Send reminders (scheduled tasks)

5. **Add Audit Trail**
   - Track who created/modified todos
   - Add audit annotations
   - Show change history

## 🎉 Congratulations!

You now have a complete, production-ready REST API demonstrating modern Java and Spring Boot practices. Study each file carefully, experiment with modifications, and don't hesitate to break things - that's how you learn!

Happy coding! 🚀
