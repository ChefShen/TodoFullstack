package com.shen.todo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Todo Entity - Represents a todo item in the database
 * 
 * Key Java Concepts Demonstrated:
 * - JPA Entity mapping (maps Java class to database table)
 * - Lombok annotations (reduces boilerplate code)
 * - Encapsulation (private fields with getters/setters via @Data)
 * - Java Bean pattern
 */
@Entity
@Table(name = "todos")
@Data  // Lombok: generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Lombok: generates no-arg constructor (required by JPA)
@AllArgsConstructor  // Lombok: generates constructor with all fields
public class Todo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    private String title;
    
    @Column(length = 1000)
    private String description;
    
    @Column(nullable = false)
    private Boolean completed = false;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp  // Automatically sets timestamp on creation
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    @UpdateTimestamp  // Automatically updates timestamp on modification
    private LocalDateTime updatedAt;
    
    // Custom constructor for creating new todos (without ID and timestamps)
    public Todo(String title, String description) {
        this.title = title;
        this.description = description;
        this.completed = false;
    }
}
