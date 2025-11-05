package com.shen.todo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * TodoRequest DTO (Data Transfer Object)
 * Used for creating and updating todos
 * 
 * Key Java Concepts Demonstrated:
 * - DTO pattern (separates API contract from database model)
 * - Bean Validation (validates input data)
 * - Lombok annotations
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoRequest {
    
    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 200, message = "Title must be between 1 and 200 characters")
    private String title;
    
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;
    
    private Boolean completed;
}
