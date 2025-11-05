package com.shen.todo.service;

import com.shen.todo.dto.TodoRequest;
import com.shen.todo.dto.TodoResponse;
import com.shen.todo.exception.ResourceNotFoundException;
import com.shen.todo.model.Todo;
import com.shen.todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * TodoService - Business Logic Layer
 * 
 * Key Java Concepts Demonstrated:
 * - Service layer pattern (separates business logic from controllers)
 * - Dependency Injection (via constructor injection)
 * - Transactions (@Transactional)
 * - Stream API (modern Java functional programming)
 * - Optional handling
 * - Logging
 */
@Service
@RequiredArgsConstructor  // Lombok: generates constructor for final fields (dependency injection)
@Slf4j  // Lombok: provides logging via 'log' variable
@Transactional  // All methods run in database transactions
public class TodoService {
    
    private final TodoRepository todoRepository;
    
    /**
     * Get all todos
     * Demonstrates: Stream API, method references
     */
    public List<TodoResponse> getAllTodos() {
        log.info("Fetching all todos");
        return todoRepository.findAll()
                .stream()
                .map(TodoResponse::fromEntity)  // Method reference
                .collect(Collectors.toList());
    }
    
    /**
     * Get todo by ID
     * Demonstrates: Optional handling, exception throwing
     */
    public TodoResponse getTodoById(Long id) {
        log.info("Fetching todo with id: {}", id);
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Todo not found with id: " + id));
        return TodoResponse.fromEntity(todo);
    }
    
    /**
     * Create new todo
     * Demonstrates: Entity creation, DTO to Entity conversion
     */
    public TodoResponse createTodo(TodoRequest request) {
        log.info("Creating new todo: {}", request.getTitle());
        
        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(request.getCompleted() != null ? request.getCompleted() : false);
        
        Todo savedTodo = todoRepository.save(todo);
        log.info("Todo created with id: {}", savedTodo.getId());
        
        return TodoResponse.fromEntity(savedTodo);
    }
    
    /**
     * Update existing todo
     * Demonstrates: Entity update, partial updates, validation
     */
    public TodoResponse updateTodo(Long id, TodoRequest request) {
        log.info("Updating todo with id: {}", id);
        
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Todo not found with id: " + id));
        
        // Update only provided fields
        if (request.getTitle() != null) {
            todo.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            todo.setDescription(request.getDescription());
        }
        if (request.getCompleted() != null) {
            todo.setCompleted(request.getCompleted());
        }
        
        Todo updatedTodo = todoRepository.save(todo);
        log.info("Todo updated successfully");
        
        return TodoResponse.fromEntity(updatedTodo);
    }
    
    /**
     * Delete todo
     * Demonstrates: Delete operations, void methods
     */
    public void deleteTodo(Long id) {
        log.info("Deleting todo with id: {}", id);
        
        if (!todoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Todo not found with id: " + id);
        }
        
        todoRepository.deleteById(id);
        log.info("Todo deleted successfully");
    }
    
    /**
     * Get todos by completion status
     * Demonstrates: Custom repository methods, filtering
     */
    public List<TodoResponse> getTodosByStatus(Boolean completed) {
        log.info("Fetching todos with completed status: {}", completed);
        return todoRepository.findByCompleted(completed)
                .stream()
                .map(TodoResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * Search todos by title
     * Demonstrates: Search functionality, case-insensitive queries
     */
    public List<TodoResponse> searchTodos(String keyword) {
        log.info("Searching todos with keyword: {}", keyword);
        return todoRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(TodoResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * Get statistics
     * Demonstrates: Aggregation, record types (Java 14+)
     */
    public TodoStats getStats() {
        log.info("Fetching todo statistics");
        long total = todoRepository.count();
        long completed = todoRepository.countByCompleted(true);
        long pending = todoRepository.countByCompleted(false);
        
        return new TodoStats(total, completed, pending);
    }
    
    // Record for statistics (Java 14+)
    // Records are immutable data classes - perfect for DTOs
    public record TodoStats(long total, long completed, long pending) {}
}
