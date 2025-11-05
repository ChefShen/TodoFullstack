package com.shen.todo.dto;

import com.shen.todo.model.Todo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * TodoResponse DTO (Data Transfer Object)
 * Used for sending todo data to clients
 * 
 * Key Java Concepts Demonstrated:
 * - DTO pattern
 * - Static factory method pattern
 * - Encapsulation (hiding internal model structure)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoResponse {
    
    private Long id;
    private String title;
    private String description;
    private Boolean completed;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    /**
     * Static factory method to convert Entity to DTO
     * This demonstrates the Factory pattern and encapsulation
     */
    public static TodoResponse fromEntity(Todo todo) {
        return new TodoResponse(
            todo.getId(),
            todo.getTitle(),
            todo.getDescription(),
            todo.getCompleted(),
            todo.getCreatedAt(),
            todo.getUpdatedAt()
        );
    }
}
