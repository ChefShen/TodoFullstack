package com.shen.todo.controller;

import com.shen.todo.dto.TodoRequest;
import com.shen.todo.dto.TodoResponse;
import com.shen.todo.service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * TodoController - REST API Controller
 * 
 * Key Java Concepts Demonstrated:
 * - RESTful API design (GET, POST, PUT, DELETE)
 * - HTTP status codes
 * - Path variables and query parameters
 * - Request/Response handling
 * - Bean validation (@Valid)
 * - Constructor injection
 * 
 * API Endpoints:
 * GET    /api/todos           - Get all todos
 * GET    /api/todos/{id}      - Get todo by ID
 * POST   /api/todos           - Create new todo
 * PUT    /api/todos/{id}      - Update todo
 * DELETE /api/todos/{id}      - Delete todo
 * GET    /api/todos/status    - Get todos by completion status
 * GET    /api/todos/search    - Search todos by keyword
 * GET    /api/todos/stats     - Get todo statistics
 */
@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")  // Allow CORS for frontend development
public class TodoController {
    
    private final TodoService todoService;
    
    /**
     * GET /api/todos
     * Get all todos
     */
    @GetMapping
    public ResponseEntity<List<TodoResponse>> getAllTodos() {
        List<TodoResponse> todos = todoService.getAllTodos();
        return ResponseEntity.ok(todos);
    }
    
    /**
     * GET /api/todos/{id}
     * Get specific todo by ID
     * 
     * Demonstrates: @PathVariable for extracting ID from URL
     */
    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getTodoById(@PathVariable Long id) {
        TodoResponse todo = todoService.getTodoById(id);
        return ResponseEntity.ok(todo);
    }
    
    /**
     * POST /api/todos
     * Create new todo
     * 
     * Demonstrates: @RequestBody for JSON parsing, @Valid for validation
     * Returns 201 CREATED status with created resource
     */
    @PostMapping
    public ResponseEntity<TodoResponse> createTodo(@Valid @RequestBody TodoRequest request) {
        TodoResponse createdTodo = todoService.createTodo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTodo);
    }
    
    /**
     * PUT /api/todos/{id}
     * Update existing todo
     * 
     * Demonstrates: Combining @PathVariable and @RequestBody
     */
    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> updateTodo(
            @PathVariable Long id,
            @Valid @RequestBody TodoRequest request) {
        TodoResponse updatedTodo = todoService.updateTodo(id, request);
        return ResponseEntity.ok(updatedTodo);
    }
    
    /**
     * DELETE /api/todos/{id}
     * Delete todo
     * 
     * Demonstrates: DELETE method, 204 NO CONTENT response
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * GET /api/todos/status?completed=true
     * Get todos by completion status
     * 
     * Demonstrates: @RequestParam for query parameters
     */
    @GetMapping("/status")
    public ResponseEntity<List<TodoResponse>> getTodosByStatus(
            @RequestParam(required = false) Boolean completed) {
        List<TodoResponse> todos = todoService.getTodosByStatus(completed);
        return ResponseEntity.ok(todos);
    }
    
    /**
     * GET /api/todos/search?keyword=shopping
     * Search todos by keyword in title
     * 
     * Demonstrates: Search functionality with query parameters
     */
    @GetMapping("/search")
    public ResponseEntity<List<TodoResponse>> searchTodos(
            @RequestParam String keyword) {
        List<TodoResponse> todos = todoService.searchTodos(keyword);
        return ResponseEntity.ok(todos);
    }
    
    /**
     * GET /api/todos/stats
     * Get todo statistics
     * 
     * Demonstrates: Aggregate data endpoints
     */
    @GetMapping("/stats")
    public ResponseEntity<TodoService.TodoStats> getStats() {
        TodoService.TodoStats stats = todoService.getStats();
        return ResponseEntity.ok(stats);
    }
}
