package com.shen.todo.exception;

/**
 * Custom Exception for Resource Not Found scenarios
 * 
 * Key Java Concepts Demonstrated:
 * - Custom exceptions (extends RuntimeException)
 * - Exception handling
 * - Constructor overloading
 */
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
