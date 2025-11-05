# Java Learning Project - Todo REST API

A complete, production-ready REST API built with **Java 21** and **Spring Boot 3.4** to help you learn modern Java development through hands-on practice.

## 🎯 What's Included

This project is a comprehensive **Todo Management API** that demonstrates:

### Core Java Concepts
- ✅ Object-Oriented Programming (Classes, Interfaces, Inheritance)
- ✅ Generics and Collections
- ✅ Lambda Expressions and Method References
- ✅ Stream API (Functional Programming)
- ✅ Records (Java 14+)
- ✅ Optional Handling
- ✅ Exception Handling

### Spring Boot Features
- ✅ RESTful API Design (GET, POST, PUT, DELETE)
- ✅ Layered Architecture (Controller → Service → Repository)
- ✅ Dependency Injection
- ✅ JPA/Hibernate (Database ORM)
- ✅ Bean Validation
- ✅ Global Exception Handling
- ✅ DTO Pattern
- ✅ Comprehensive Testing (JUnit 5 + Mockito)

## 🚀 Quick Start

### Prerequisites
- Java 21 (installed ✅)
- PostgreSQL (or use H2 in-memory database)
- Gradle (included via wrapper)

### Run the Application
```bash
cd backend
./gradlew bootRun
```

API available at: **http://localhost:8080**

### Run Tests
```bash
cd backend
./gradlew test
```

All 20+ tests passing! ✅

## 📚 Learning Resources

### Start Here
1. **[QUICK_START.md](QUICK_START.md)** - Get up and running in minutes
2. **[JAVA_LEARNING_GUIDE.md](JAVA_LEARNING_GUIDE.md)** - Comprehensive learning path
3. **[API_TESTING.md](API_TESTING.md)** - Test all endpoints with cURL

### Code Examples
- **`backend/src/main/java/com/shen/todo/examples/JavaConceptExamples.java`** - Learn Java concepts by example

## 🏗️ Project Structure

```
backend/src/main/java/com/shen/todo/
├── controller/     # REST API endpoints
├── service/        # Business logic
├── repository/     # Data access layer
├── model/          # Database entities
├── dto/            # Request/Response objects
├── exception/      # Error handling
└── examples/       # Learning examples
```

## 🎓 What You'll Learn

### Beginner Level
- How Spring Boot applications work
- Creating REST APIs
- Database operations with JPA
- Request/response handling
- Input validation

### Intermediate Level
- Layered architecture patterns
- Dependency injection
- Stream API and functional programming
- Custom exception handling
- Unit and integration testing

### Advanced Level
- Design patterns (Factory, Repository, DTO)
- Transaction management
- Test-driven development
- API best practices
- Clean architecture principles

## 📖 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/todos` | Get all todos |
| GET | `/api/todos/{id}` | Get todo by ID |
| POST | `/api/todos` | Create new todo |
| PUT | `/api/todos/{id}` | Update todo |
| DELETE | `/api/todos/{id}` | Delete todo |
| GET | `/api/todos/status?completed=true` | Filter by status |
| GET | `/api/todos/search?keyword=java` | Search todos |
| GET | `/api/todos/stats` | Get statistics |

## 🧪 Example Usage

### Create a Todo
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Java","description":"Master Spring Boot","completed":false}'
```

### Get All Todos
```bash
curl http://localhost:8080/api/todos
```

### Get Statistics
```bash
curl http://localhost:8080/api/todos/stats
```

## 💡 Practice Exercises

1. **Add Priority Field** - Learn enums and database migrations
2. **Add Due Dates** - Work with Java date/time API
3. **Add User Authentication** - Learn Spring Security
4. **Add Pagination** - Handle large datasets
5. **Add Caching** - Improve performance

Detailed exercises in [JAVA_LEARNING_GUIDE.md](JAVA_LEARNING_GUIDE.md)

## ✨ Key Features

- **Production-Ready Code** - Best practices and patterns
- **Comprehensive Comments** - Every concept explained
- **Full Test Coverage** - Learn testing from examples
- **Error Handling** - Proper validation and error responses
- **Clean Architecture** - Separation of concerns
- **Modern Java** - Using Java 21 features

## 🔧 Technology Stack

- **Java 21** - Latest LTS version
- **Spring Boot 3.4.3** - Modern Spring framework
- **Spring Data JPA** - Database abstraction
- **Hibernate** - ORM framework
- **PostgreSQL** - Production database
- **H2** - In-memory testing database
- **Lombok** - Reduce boilerplate
- **JUnit 5** - Testing framework
- **Mockito** - Mocking framework
- **Gradle** - Build tool

## 📊 Test Results

```
✅ 20+ tests passing
✅ Service layer tests
✅ Controller integration tests
✅ Context loading tests
✅ Validation tests
```

## 🤝 Learning Approach

1. **Read the code** - Every file has detailed comments
2. **Run the application** - See it in action
3. **Test the endpoints** - Use cURL or Postman
4. **Modify the code** - Learn by experimenting
5. **Break things** - Best way to understand
6. **Fix them** - Solidify your knowledge
7. **Write tests** - Verify your changes

## 📝 Next Steps

After mastering this project:
- Add more features (see exercises)
- Build a frontend (React, Vue, or Angular)
- Deploy to cloud (Heroku, AWS, Azure)
- Learn microservices architecture
- Explore reactive programming (WebFlux)
- Add monitoring and metrics

## 🎉 You're Ready!

You now have everything you need to learn Java and Spring Boot effectively. Don't just read—**code**, **experiment**, and **build**!

Happy Learning! 🚀

---

*Created as a comprehensive learning resource for Java developers of all levels.*