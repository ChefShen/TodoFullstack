# Quick Start Guide - Java Todo API

## 🚀 Run the Application

### 1. Set up PostgreSQL Database
```bash
# Option 1: Using Docker (recommended for quick start)
docker run --name postgres-todo \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=tododb \
  -p 5432:5432 \
  -d postgres:16

# Option 2: Install PostgreSQL locally
# Then create database:
createdb tododb
```

### 2. Start the Application
```bash
cd backend
./gradlew bootRun
```

Server runs on: **http://localhost:8080**

### 3. Test the API

#### Create a Todo
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Java Basics","description":"Study OOP concepts","completed":false}'
```

#### Get All Todos
```bash
curl http://localhost:8080/api/todos
```

#### Get Todo by ID
```bash
curl http://localhost:8080/api/todos/1
```

#### Update Todo
```bash
curl -X PUT http://localhost:8080/api/todos/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Java Basics","completed":true}'
```

#### Delete Todo
```bash
curl -X DELETE http://localhost:8080/api/todos/1
```

#### Get Statistics
```bash
curl http://localhost:8080/api/todos/stats
```

#### Search Todos
```bash
curl "http://localhost:8080/api/todos/search?keyword=Java"
```

## 🧪 Run Tests
```bash
cd backend
./gradlew test
```

## 📚 What You've Built

### Architecture Layers
```
Controller → Service → Repository → Database
   ↓           ↓           ↓
REST API   Business    Data Access
           Logic       Layer
```

### Key Files to Study (in order)

1. **`model/Todo.java`** - Entity/Database model
   - JPA annotations
   - Lombok for boilerplate reduction
   - Database mapping

2. **`repository/TodoRepository.java`** - Data access
   - Spring Data JPA
   - Query methods
   - No SQL needed!

3. **`dto/TodoRequest.java` & `TodoResponse.java`** - DTOs
   - Input validation
   - API contract separation
   - Clean architecture

4. **`service/TodoService.java`** - Business logic
   - Service layer pattern
   - Transaction management
   - Stream API usage

5. **`controller/TodoController.java`** - REST endpoints
   - HTTP methods
   - Request/response handling
   - Status codes

6. **`exception/`** - Error handling
   - Custom exceptions
   - Global exception handler
   - Proper HTTP errors

7. **`test/`** - Unit & Integration tests
   - JUnit 5
   - Mockito
   - MockMvc

## 💡 Java Concepts You're Learning

### Beginner Level ✅
- [x] Classes and Objects
- [x] Constructors
- [x] Getters/Setters (Lombok)
- [x] Annotations
- [x] Interfaces
- [x] Exception handling

### Intermediate Level 🔥
- [x] Dependency Injection
- [x] Generics (`List<Todo>`, `Optional<Todo>`)
- [x] Lambda expressions
- [x] Stream API
- [x] Records (modern Java)
- [x] Optional handling

### Advanced Level 🚀
- [x] Layered architecture
- [x] Design patterns (Factory, Repository, DTO)
- [x] AOP (Aspect-Oriented Programming)
- [x] JPA/ORM
- [x] Testing strategies
- [x] RESTful API design

## 🎯 Practice Exercises

### Exercise 1: Add Priority Field
**Goal:** Learn about enums and database migrations

```java
// 1. Create enum
public enum Priority {
    LOW, MEDIUM, HIGH
}

// 2. Add to Todo entity
@Enumerated(EnumType.STRING)
private Priority priority;

// 3. Update DTOs and service
// 4. Add filtering by priority
```

### Exercise 2: Add Due Date
**Goal:** Work with dates and time

```java
// Add to Todo.java
private LocalDateTime dueDate;

// Create method to find overdue todos
List<Todo> findByDueDateBeforeAndCompletedFalse(LocalDateTime date);
```

### Exercise 3: Add User Authentication
**Goal:** Learn Spring Security

```bash
# Add dependency
implementation 'org.springframework.boot:spring-boot-starter-security'

# Create User entity with one-to-many relationship to Todo
```

### Exercise 4: Add Pagination
**Goal:** Handle large datasets efficiently

```java
// Update repository
Page<Todo> findAll(Pageable pageable);

// Update controller
@GetMapping
public Page<TodoResponse> getAllTodos(Pageable pageable) {
    return todoService.getAllTodos(pageable);
}
```

### Exercise 5: Add Caching
**Goal:** Improve performance

```java
// Add dependency
implementation 'org.springframework.boot:spring-boot-starter-cache'

// Enable caching
@EnableCaching

// Add to service methods
@Cacheable("todos")
public TodoResponse getTodoById(Long id) { ... }

@CacheEvict(value = "todos", allEntries = true)
public void deleteTodo(Long id) { ... }
```

## 🐛 Troubleshooting

### Problem: Port 8080 already in use
```bash
# Find process
lsof -i :8080

# Kill it
kill -9 <PID>

# Or change port in application.properties
server.port=8081
```

### Problem: Database connection error
- Check PostgreSQL is running: `pg_isready`
- Verify credentials in `application.properties`
- Check database exists: `psql -l`

### Problem: Tests failing
```bash
# Clean and rebuild
./gradlew clean test

# Run specific test
./gradlew test --tests TodoServiceTest
```

## 📖 Learn More

### Official Docs
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Hibernate ORM](https://hibernate.org/orm/documentation/)

### Tutorials
- [Baeldung Spring](https://www.baeldung.com/spring-tutorial)
- [Java Brains YouTube](https://www.youtube.com/c/JavaBrainsChannel)
- [Spring Academy](https://spring.academy/)

### Books
- "Spring Boot in Action" - Craig Walls
- "Effective Java" - Joshua Bloch
- "Clean Code" - Robert C. Martin

## 🎉 Next Steps

1. **Study each file carefully** - Read the comments
2. **Run the application** - Test all endpoints
3. **Modify existing code** - Break things and fix them
4. **Add new features** - Try the practice exercises
5. **Write more tests** - Aim for high coverage
6. **Learn debugging** - Use IntelliJ IDEA or VS Code debugger

**Remember:** The best way to learn is by doing! Don't just read the code - modify it, break it, fix it, and understand why it works.

Happy Coding! 🚀
