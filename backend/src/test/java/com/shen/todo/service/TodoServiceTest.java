package com.shen.todo.service;

import com.shen.todo.dto.TodoRequest;
import com.shen.todo.dto.TodoResponse;
import com.shen.todo.exception.ResourceNotFoundException;
import com.shen.todo.model.Todo;
import com.shen.todo.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

/**
 * TodoServiceTest - Unit tests for TodoService
 * 
 * Key Java Testing Concepts Demonstrated:
 * - JUnit 5 testing framework
 * - Mockito for mocking dependencies
 * - Test organization (@BeforeEach, @Test, @DisplayName)
 * - Assertions (assertEquals, assertThrows, assertTrue, etc.)
 * - Test doubles (mocks)
 * - AAA pattern (Arrange, Act, Assert)
 */
@ExtendWith(MockitoExtension.class)  // Enable Mockito annotations
@DisplayName("TodoService Tests")
class TodoServiceTest {
    
    @Mock  // Create mock instance of TodoRepository
    private TodoRepository todoRepository;
    
    @InjectMocks  // Inject mocks into TodoService
    private TodoService todoService;
    
    private Todo testTodo;
    private TodoRequest testRequest;
    
    /**
     * Setup method runs before each test
     * Demonstrates: Test setup, test data preparation
     */
    @BeforeEach
    void setUp() {
        testTodo = new Todo();
        testTodo.setId(1L);
        testTodo.setTitle("Test Todo");
        testTodo.setDescription("Test Description");
        testTodo.setCompleted(false);
        
        testRequest = new TodoRequest();
        testRequest.setTitle("New Todo");
        testRequest.setDescription("New Description");
        testRequest.setCompleted(false);
    }
    
    /**
     * Test: Get all todos successfully
     * Demonstrates: Basic test structure, mocking, assertions
     */
    @Test
    @DisplayName("Should return all todos")
    void getAllTodos_ShouldReturnAllTodos() {
        // Arrange - Setup test data and mock behavior
        List<Todo> todos = Arrays.asList(testTodo);
        when(todoRepository.findAll()).thenReturn(todos);
        
        // Act - Execute the method being tested
        List<TodoResponse> result = todoService.getAllTodos();
        
        // Assert - Verify the results
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testTodo.getTitle(), result.get(0).getTitle());
        
        // Verify mock interactions
        verify(todoRepository, times(1)).findAll();
    }
    
    /**
     * Test: Get todo by ID successfully
     * Demonstrates: Optional handling in tests
     */
    @Test
    @DisplayName("Should return todo when ID exists")
    void getTodoById_WhenExists_ShouldReturnTodo() {
        // Arrange
        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));
        
        // Act
        TodoResponse result = todoService.getTodoById(1L);
        
        // Assert
        assertNotNull(result);
        assertEquals(testTodo.getId(), result.getId());
        assertEquals(testTodo.getTitle(), result.getTitle());
        
        verify(todoRepository, times(1)).findById(1L);
    }
    
    /**
     * Test: Get todo by ID throws exception when not found
     * Demonstrates: Testing exception scenarios
     */
    @Test
    @DisplayName("Should throw exception when todo not found")
    void getTodoById_WhenNotExists_ShouldThrowException() {
        // Arrange
        when(todoRepository.findById(anyLong())).thenReturn(Optional.empty());
        
        // Act & Assert - Using assertThrows
        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> todoService.getTodoById(999L)
        );
        
        assertTrue(exception.getMessage().contains("Todo not found"));
        verify(todoRepository, times(1)).findById(999L);
    }
    
    /**
     * Test: Create new todo successfully
     * Demonstrates: Testing create operations
     */
    @Test
    @DisplayName("Should create new todo")
    void createTodo_ShouldReturnCreatedTodo() {
        // Arrange
        when(todoRepository.save(any(Todo.class))).thenReturn(testTodo);
        
        // Act
        TodoResponse result = todoService.createTodo(testRequest);
        
        // Assert
        assertNotNull(result);
        assertEquals(testTodo.getId(), result.getId());
        
        verify(todoRepository, times(1)).save(any(Todo.class));
    }
    
    /**
     * Test: Update todo successfully
     * Demonstrates: Testing update operations
     */
    @Test
    @DisplayName("Should update existing todo")
    void updateTodo_WhenExists_ShouldReturnUpdatedTodo() {
        // Arrange
        TodoRequest updateRequest = new TodoRequest();
        updateRequest.setTitle("Updated Title");
        updateRequest.setCompleted(true);
        
        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));
        when(todoRepository.save(any(Todo.class))).thenReturn(testTodo);
        
        // Act
        TodoResponse result = todoService.updateTodo(1L, updateRequest);
        
        // Assert
        assertNotNull(result);
        verify(todoRepository, times(1)).findById(1L);
        verify(todoRepository, times(1)).save(any(Todo.class));
    }
    
    /**
     * Test: Delete todo successfully
     * Demonstrates: Testing void methods
     */
    @Test
    @DisplayName("Should delete todo when exists")
    void deleteTodo_WhenExists_ShouldDeleteSuccessfully() {
        // Arrange
        when(todoRepository.existsById(1L)).thenReturn(true);
        doNothing().when(todoRepository).deleteById(1L);
        
        // Act
        todoService.deleteTodo(1L);
        
        // Assert
        verify(todoRepository, times(1)).existsById(1L);
        verify(todoRepository, times(1)).deleteById(1L);
    }
    
    /**
     * Test: Get todos by status
     * Demonstrates: Testing filtering operations
     */
    @Test
    @DisplayName("Should return todos filtered by completion status")
    void getTodosByStatus_ShouldReturnFilteredTodos() {
        // Arrange
        List<Todo> completedTodos = Arrays.asList(testTodo);
        when(todoRepository.findByCompleted(true)).thenReturn(completedTodos);
        
        // Act
        List<TodoResponse> result = todoService.getTodosByStatus(true);
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(todoRepository, times(1)).findByCompleted(true);
    }
    
    /**
     * Test: Search todos by keyword
     * Demonstrates: Testing search functionality
     */
    @Test
    @DisplayName("Should return todos matching keyword")
    void searchTodos_ShouldReturnMatchingTodos() {
        // Arrange
        String keyword = "Test";
        List<Todo> matchingTodos = Arrays.asList(testTodo);
        when(todoRepository.findByTitleContainingIgnoreCase(keyword))
            .thenReturn(matchingTodos);
        
        // Act
        List<TodoResponse> result = todoService.searchTodos(keyword);
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(todoRepository, times(1))
            .findByTitleContainingIgnoreCase(keyword);
    }
    
    /**
     * Test: Get statistics
     * Demonstrates: Testing aggregate operations
     */
    @Test
    @DisplayName("Should return correct statistics")
    void getStats_ShouldReturnCorrectStats() {
        // Arrange
        when(todoRepository.count()).thenReturn(10L);
        when(todoRepository.countByCompleted(true)).thenReturn(6L);
        when(todoRepository.countByCompleted(false)).thenReturn(4L);
        
        // Act
        TodoService.TodoStats stats = todoService.getStats();
        
        // Assert
        assertNotNull(stats);
        assertEquals(10L, stats.total());
        assertEquals(6L, stats.completed());
        assertEquals(4L, stats.pending());
        
        verify(todoRepository, times(1)).count();
        verify(todoRepository, times(1)).countByCompleted(true);
        verify(todoRepository, times(1)).countByCompleted(false);
    }
}
