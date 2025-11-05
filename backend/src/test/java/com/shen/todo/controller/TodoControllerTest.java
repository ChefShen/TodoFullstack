package com.shen.todo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.shen.todo.dto.TodoRequest;
import com.shen.todo.dto.TodoResponse;
import com.shen.todo.exception.ResourceNotFoundException;
import com.shen.todo.service.TodoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

/**
 * TodoControllerTest - Integration tests for TodoController
 * 
 * Key Java Testing Concepts Demonstrated:
 * - Spring MVC testing with @WebMvcTest
 * - MockMvc for testing REST endpoints
 * - JSON serialization/deserialization
 * - Testing HTTP requests and responses
 * - Hamcrest matchers for assertions
 */
@WebMvcTest(TodoController.class)  // Load only web layer for this controller
@DisplayName("TodoController Tests")
class TodoControllerTest {
    
    @Autowired
    private MockMvc mockMvc;  // For making HTTP requests in tests
    
    @Autowired
    private ObjectMapper objectMapper;  // For JSON conversion
    
    @MockBean  // Mock the service layer (Spring Boot 3.x compatible)
    private TodoService todoService;
    
    private TodoResponse testTodoResponse;
    private TodoRequest testTodoRequest;
    
    @BeforeEach
    void setUp() {
        testTodoResponse = new TodoResponse(
            1L,
            "Test Todo",
            "Test Description",
            false,
            LocalDateTime.now(),
            LocalDateTime.now()
        );
        
        testTodoRequest = new TodoRequest(
            "New Todo",
            "New Description",
            false
        );
    }
    
    /**
     * Test: GET /api/todos - Get all todos
     * Demonstrates: Testing GET requests, JSON response
     */
    @Test
    @DisplayName("GET /api/todos should return all todos")
    void getAllTodos_ShouldReturnTodoList() throws Exception {
        // Arrange
        List<TodoResponse> todos = Arrays.asList(testTodoResponse);
        when(todoService.getAllTodos()).thenReturn(todos);
        
        // Act & Assert
        mockMvc.perform(get("/api/todos"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$", hasSize(1)))
            .andExpect(jsonPath("$[0].id", is(1)))
            .andExpect(jsonPath("$[0].title", is("Test Todo")))
            .andExpect(jsonPath("$[0].completed", is(false)));
        
        verify(todoService, times(1)).getAllTodos();
    }
    
    /**
     * Test: GET /api/todos/{id} - Get todo by ID
     * Demonstrates: Testing path variables
     */
    @Test
    @DisplayName("GET /api/todos/{id} should return todo when exists")
    void getTodoById_WhenExists_ShouldReturnTodo() throws Exception {
        // Arrange
        when(todoService.getTodoById(1L)).thenReturn(testTodoResponse);
        
        // Act & Assert
        mockMvc.perform(get("/api/todos/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id", is(1)))
            .andExpect(jsonPath("$.title", is("Test Todo")));
        
        verify(todoService, times(1)).getTodoById(1L);
    }
    
    /**
     * Test: GET /api/todos/{id} - Not found scenario
     * Demonstrates: Testing error responses
     */
    @Test
    @DisplayName("GET /api/todos/{id} should return 404 when not found")
    void getTodoById_WhenNotExists_ShouldReturn404() throws Exception {
        // Arrange
        when(todoService.getTodoById(999L))
            .thenThrow(new ResourceNotFoundException("Todo not found"));
        
        // Act & Assert
        mockMvc.perform(get("/api/todos/999"))
            .andExpect(status().isNotFound());
        
        verify(todoService, times(1)).getTodoById(999L);
    }
    
    /**
     * Test: POST /api/todos - Create new todo
     * Demonstrates: Testing POST requests with request body
     */
    @Test
    @DisplayName("POST /api/todos should create new todo")
    void createTodo_WithValidRequest_ShouldReturnCreatedTodo() throws Exception {
        // Arrange
        when(todoService.createTodo(org.mockito.ArgumentMatchers.any(TodoRequest.class)))
            .thenReturn(testTodoResponse);
        
        // Act & Assert
        mockMvc.perform(post("/api/todos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testTodoRequest)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id", is(1)))
            .andExpect(jsonPath("$.title", is("Test Todo")));
        
        verify(todoService, times(1)).createTodo(org.mockito.ArgumentMatchers.any(TodoRequest.class));
    }
    
    /**
     * Test: POST /api/todos - Validation error
     * Demonstrates: Testing validation
     */
    @Test
    @DisplayName("POST /api/todos should return 400 when title is blank")
    void createTodo_WithBlankTitle_ShouldReturn400() throws Exception {
        // Arrange
        TodoRequest invalidRequest = new TodoRequest("", "Description", false);
        
        // Act & Assert
        mockMvc.perform(post("/api/todos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidRequest)))
            .andExpect(status().isBadRequest());
        
        verify(todoService, never()).createTodo(org.mockito.ArgumentMatchers.any());
    }
    
    /**
     * Test: PUT /api/todos/{id} - Update todo
     * Demonstrates: Testing PUT requests
     */
    @Test
    @DisplayName("PUT /api/todos/{id} should update todo")
    void updateTodo_WithValidRequest_ShouldReturnUpdatedTodo() throws Exception {
        // Arrange
        when(todoService.updateTodo(eq(1L), org.mockito.ArgumentMatchers.any(TodoRequest.class)))
            .thenReturn(testTodoResponse);
        
        // Act & Assert
        mockMvc.perform(put("/api/todos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testTodoRequest)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id", is(1)));
        
        verify(todoService, times(1)).updateTodo(eq(1L), org.mockito.ArgumentMatchers.any(TodoRequest.class));
    }
    
    /**
     * Test: DELETE /api/todos/{id} - Delete todo
     * Demonstrates: Testing DELETE requests
     */
    @Test
    @DisplayName("DELETE /api/todos/{id} should delete todo")
    void deleteTodo_WhenExists_ShouldReturn204() throws Exception {
        // Arrange
        doNothing().when(todoService).deleteTodo(1L);
        
        // Act & Assert
        mockMvc.perform(delete("/api/todos/1"))
            .andExpect(status().isNoContent());
        
        verify(todoService, times(1)).deleteTodo(1L);
    }
    
    /**
     * Test: GET /api/todos/status?completed=true
     * Demonstrates: Testing query parameters
     */
    @Test
    @DisplayName("GET /api/todos/status should filter by completion status")
    void getTodosByStatus_ShouldReturnFilteredTodos() throws Exception {
        // Arrange
        List<TodoResponse> todos = Arrays.asList(testTodoResponse);
        when(todoService.getTodosByStatus(true)).thenReturn(todos);
        
        // Act & Assert
        mockMvc.perform(get("/api/todos/status")
                .param("completed", "true"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(1)));
        
        verify(todoService, times(1)).getTodosByStatus(true);
    }
    
    /**
     * Test: GET /api/todos/search?keyword=test
     * Demonstrates: Testing search endpoints
     */
    @Test
    @DisplayName("GET /api/todos/search should return matching todos")
    void searchTodos_ShouldReturnMatchingTodos() throws Exception {
        // Arrange
        List<TodoResponse> todos = Arrays.asList(testTodoResponse);
        when(todoService.searchTodos("test")).thenReturn(todos);
        
        // Act & Assert
        mockMvc.perform(get("/api/todos/search")
                .param("keyword", "test"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(1)));
        
        verify(todoService, times(1)).searchTodos("test");
    }
    
    /**
     * Test: GET /api/todos/stats
     * Demonstrates: Testing aggregate endpoints
     */
    @Test
    @DisplayName("GET /api/todos/stats should return statistics")
    void getStats_ShouldReturnStatistics() throws Exception {
        // Arrange
        TodoService.TodoStats stats = new TodoService.TodoStats(10, 6, 4);
        when(todoService.getStats()).thenReturn(stats);
        
        // Act & Assert
        mockMvc.perform(get("/api/todos/stats"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.total", is(10)))
            .andExpect(jsonPath("$.completed", is(6)))
            .andExpect(jsonPath("$.pending", is(4)));
        
        verify(todoService, times(1)).getStats();
    }
}
