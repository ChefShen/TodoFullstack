package com.shen.todo.repository;

import com.shen.todo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * TodoRepository - Data Access Layer
 * 
 * Key Java Concepts Demonstrated:
 * - Interface (defines contract without implementation)
 * - Inheritance (extends JpaRepository)
 * - Generics (JpaRepository<Todo, Long>)
 * - Spring Data JPA (auto-implements CRUD methods)
 * 
 * This interface provides database operations without writing SQL!
 * Spring Data JPA automatically creates the implementation.
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    
    // Custom query methods - Spring Data JPA creates implementation automatically
    // Method names follow naming convention to generate queries
    
    /**
     * Find all todos by completion status
     * SQL equivalent: SELECT * FROM todos WHERE completed = ?
     */
    List<Todo> findByCompleted(Boolean completed);
    
    /**
     * Find todos by title containing keyword (case-insensitive)
     * SQL equivalent: SELECT * FROM todos WHERE LOWER(title) LIKE LOWER(?)
     */
    List<Todo> findByTitleContainingIgnoreCase(String keyword);
    
    /**
     * Count todos by completion status
     * SQL equivalent: SELECT COUNT(*) FROM todos WHERE completed = ?
     */
    long countByCompleted(Boolean completed);
}
