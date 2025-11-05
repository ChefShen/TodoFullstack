# API Testing Guide

## Test with cURL

### 1. Create Todos
```bash
# Create first todo
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Java Basics","description":"Study variables, loops, conditions","completed":false}'

# Create second todo
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot","description":"Build REST APIs","completed":false}'

# Create third todo
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Write Unit Tests","description":"Learn JUnit and Mockito","completed":true}'
```

### 2. Get All Todos
```bash
curl http://localhost:8080/api/todos | jq
```

### 3. Get Single Todo
```bash
curl http://localhost:8080/api/todos/1 | jq
```

### 4. Update Todo
```bash
curl -X PUT http://localhost:8080/api/todos/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Java Basics","completed":true}' | jq
```

### 5. Get Statistics
```bash
curl http://localhost:8080/api/todos/stats | jq
```

### 6. Filter by Status
```bash
# Get completed todos
curl "http://localhost:8080/api/todos/status?completed=true" | jq

# Get pending todos  
curl "http://localhost:8080/api/todos/status?completed=false" | jq
```

### 7. Search Todos
```bash
curl "http://localhost:8080/api/todos/search?keyword=Java" | jq
```

### 8. Delete Todo
```bash
curl -X DELETE http://localhost:8080/api/todos/1
```

## Test with HTTPie (Alternative)

```bash
# Install httpie
pip install httpie

# Create todo
http POST :8080/api/todos title="Learn Java" completed:=false

# Get all
http :8080/api/todos

# Update
http PUT :8080/api/todos/1 completed:=true

# Delete
http DELETE :8080/api/todos/1
```

## Test with Postman

1. Import this collection: Create new collection "Todo API"
2. Add requests:
   - GET http://localhost:8080/api/todos
   - POST http://localhost:8080/api/todos (with JSON body)
   - PUT http://localhost:8080/api/todos/1 (with JSON body)
   - DELETE http://localhost:8080/api/todos/1

## Expected Responses

### Success - Create Todo (201 Created)
```json
{
  "id": 1,
  "title": "Learn Java Basics",
  "description": "Study variables, loops, conditions",
  "completed": false,
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

### Success - Get All Todos (200 OK)
```json
[
  {
    "id": 1,
    "title": "Learn Java Basics",
    "description": "Study variables, loops, conditions",
    "completed": true,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T11:00:00"
  }
]
```

### Success - Get Stats (200 OK)
```json
{
  "total": 3,
  "completed": 1,
  "pending": 2
}
```

### Error - Not Found (404)
```json
{
  "status": 404,
  "message": "Todo not found with id: 999",
  "timestamp": "2024-01-15T10:30:00"
}
```

### Error - Validation Error (400)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "errors": {
    "title": "Title is required"
  }
}
```

## Testing Validation

### Test empty title (should fail)
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"","description":"Test"}' -i
# Should return 400 Bad Request
```

### Test title too long (should fail)
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"'$(printf 'A%.0s' {1..250})'","description":"Test"}' -i
# Should return 400 Bad Request
```

### Test description too long (should fail)
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"Test","description":"'$(printf 'A%.0s' {1..1500})'"}' -i
# Should return 400 Bad Request
```

## Run Unit Tests

```bash
cd backend

# Run all tests
./gradlew test

# Run specific test class
./gradlew test --tests TodoServiceTest

# Run with more details
./gradlew test --info

# Generate test report
./gradlew test
# Open: build/reports/tests/test/index.html
```
