package com.shen.todo.examples;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Java Concept Examples - Learn by Example
 * 
 * This file demonstrates key Java concepts used in the Todo application.
 * Study these examples to understand modern Java programming.
 * 
 * NOT meant to be run - just for learning!
 */
public class JavaConceptExamples {
    
    // ============================================
    // 1. CLASSES AND OBJECTS
    // ============================================
    
    /**
     * A simple class demonstrating encapsulation
     */
    static class Person {
        // Private fields (encapsulation)
        private String name;
        private int age;
        
        // Constructor
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        // Getters and Setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }
        
        // Method
        public void introduce() {
            System.out.println("Hi, I'm " + name + " and I'm " + age + " years old.");
        }
    }
    
    // ============================================
    // 2. INTERFACES
    // ============================================
    
    interface Printable {
        void print();  // Abstract method
        
        // Default method (Java 8+)
        default void printWithTimestamp() {
            System.out.println("[" + LocalDateTime.now() + "] ");
            print();
        }
    }
    
    static class Document implements Printable {
        private String content;
        
        public Document(String content) {
            this.content = content;
        }
        
        @Override
        public void print() {
            System.out.println(content);
        }
    }
    
    // ============================================
    // 3. GENERICS
    // ============================================
    
    /**
     * Generic class - works with any type T
     */
    static class Box<T> {
        private T content;
        
        public void set(T content) {
            this.content = content;
        }
        
        public T get() {
            return content;
        }
    }
    
    static class GenericExamples {
        public static void demo() {
            // Box for Integers
            Box<Integer> intBox = new Box<>();
            intBox.set(42);
            Integer num = intBox.get();
            
            // Box for Strings
            Box<String> strBox = new Box<>();
            strBox.set("Hello");
            String str = strBox.get();
            
            // Generic methods
            List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
            String first = getFirst(names);  // Uses generic method below
        }
        
        // Generic method
        public static <T> T getFirst(List<T> list) {
            return list.isEmpty() ? null : list.get(0);
        }
    }
    
    // ============================================
    // 4. OPTIONAL - Handling null values safely
    // ============================================
    
    static class OptionalExamples {
        public static void demo() {
            // Creating Optionals
            Optional<String> empty = Optional.empty();
            Optional<String> nonEmpty = Optional.of("Hello");
            Optional<String> nullable = Optional.ofNullable(null);
            
            // Checking if present
            if (nonEmpty.isPresent()) {
                System.out.println(nonEmpty.get());
            }
            
            // Better way: ifPresent
            nonEmpty.ifPresent(System.out::println);
            
            // Providing default value
            String value = empty.orElse("Default");
            
            // Or throw exception
            String mustHave = nonEmpty.orElseThrow(
                () -> new RuntimeException("Value not present"));
            
            // Mapping
            Optional<Integer> length = nonEmpty.map(String::length);
        }
    }
    
    // ============================================
    // 5. LAMBDA EXPRESSIONS
    // ============================================
    
    static class LambdaExamples {
        public static void demo() {
            List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
            
            // Old way - Anonymous class
            names.forEach(new java.util.function.Consumer<String>() {
                @Override
                public void accept(String name) {
                    System.out.println(name);
                }
            });
            
            // Lambda way
            names.forEach(name -> System.out.println(name));
            
            // Even shorter - Method reference
            names.forEach(System.out::println);
            
            // Lambda with multiple parameters
            Map<String, Integer> map = new HashMap<>();
            map.put("Alice", 25);
            map.put("Bob", 30);
            map.forEach((name, age) -> 
                System.out.println(name + " is " + age + " years old"));
            
            // Lambda with block
            names.forEach(name -> {
                String upper = name.toUpperCase();
                System.out.println("Hello, " + upper);
            });
        }
    }
    
    // ============================================
    // 6. STREAM API - Functional Programming
    // ============================================
    
    static class StreamExamples {
        public static void demo() {
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
            
            // Filter - Get even numbers
            List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
            
            // Map - Square each number
            List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
            
            // Filter + Map combined
            List<Integer> evenSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
            
            // Reduce - Sum all numbers
            int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);
            
            // Or use sum()
            int sum2 = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
            
            // Find first
            Optional<Integer> first = numbers.stream()
                .filter(n -> n > 5)
                .findFirst();
            
            // Any match
            boolean hasEven = numbers.stream()
                .anyMatch(n -> n % 2 == 0);
            
            // Sorting
            List<Integer> sorted = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
            
            // Distinct
            List<Integer> withDuplicates = Arrays.asList(1, 2, 2, 3, 3, 3);
            List<Integer> distinct = withDuplicates.stream()
                .distinct()
                .collect(Collectors.toList());
            
            // Limit and Skip
            List<Integer> firstThree = numbers.stream()
                .limit(3)
                .collect(Collectors.toList());
            
            List<Integer> skipFirstTwo = numbers.stream()
                .skip(2)
                .collect(Collectors.toList());
        }
        
        // Working with custom objects
        static class TodoExample {
            private String title;
            private boolean completed;
            
            public TodoExample(String title, boolean completed) {
                this.title = title;
                this.completed = completed;
            }
            
            public String getTitle() { return title; }
            public boolean isCompleted() { return completed; }
        }
        
        public static void todoStreams() {
            List<TodoExample> todos = Arrays.asList(
                new TodoExample("Learn Java", true),
                new TodoExample("Learn Spring", false),
                new TodoExample("Build Project", false)
            );
            
            // Get completed todos
            List<TodoExample> completed = todos.stream()
                .filter(TodoExample::isCompleted)
                .collect(Collectors.toList());
            
            // Get titles of incomplete todos
            List<String> incompleteTitles = todos.stream()
                .filter(todo -> !todo.isCompleted())
                .map(TodoExample::getTitle)
                .collect(Collectors.toList());
            
            // Count completed
            long completedCount = todos.stream()
                .filter(TodoExample::isCompleted)
                .count();
            
            // Group by completion status
            Map<Boolean, List<TodoExample>> grouped = todos.stream()
                .collect(Collectors.groupingBy(TodoExample::isCompleted));
        }
    }
    
    // ============================================
    // 7. RECORDS (Java 14+) - Immutable Data Classes
    // ============================================
    
    /**
     * Record - automatically generates constructor, getters, equals, hashCode, toString
     */
    record Point(int x, int y) {
        // Compact constructor for validation
        public Point {
            if (x < 0 || y < 0) {
                throw new IllegalArgumentException("Coordinates must be positive");
            }
        }
        
        // Additional methods
        public double distanceFromOrigin() {
            return Math.sqrt(x * x + y * y);
        }
    }
    
    record TodoStats(long total, long completed, long pending) {}
    
    // ============================================
    // 8. EXCEPTION HANDLING
    // ============================================
    
    static class ExceptionExamples {
        // Checked exception - must be declared or caught
        public static void readFile(String path) throws java.io.IOException {
            // throw new java.io.IOException("File not found");
        }
        
        // Unchecked exception - runtime
        public static void divide(int a, int b) {
            if (b == 0) {
                throw new IllegalArgumentException("Cannot divide by zero");
            }
            int result = a / b;
        }
        
        // Try-catch-finally
        public static void tryExample() {
            try {
                divide(10, 0);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("This always runs");
            }
        }
        
        // Try-with-resources (auto-closeable)
        public static void tryWithResources() {
            try (Scanner scanner = new Scanner(System.in)) {
                // scanner automatically closed
            }
        }
        
        // Custom exception
        static class TodoNotFoundException extends RuntimeException {
            public TodoNotFoundException(String message) {
                super(message);
            }
        }
    }
    
    // ============================================
    // 9. FUNCTIONAL INTERFACES
    // ============================================
    
    static class FunctionalInterfaceExamples {
        public static void demo() {
            // Predicate<T> - takes T, returns boolean
            Predicate<Integer> isEven = n -> n % 2 == 0;
            System.out.println(isEven.test(4));  // true
            
            // Function<T, R> - takes T, returns R
            Function<String, Integer> length = String::length;
            System.out.println(length.apply("Hello"));  // 5
            
            // Consumer<T> - takes T, returns void
            java.util.function.Consumer<String> printer = System.out::println;
            printer.accept("Hello");
            
            // Supplier<T> - takes nothing, returns T
            java.util.function.Supplier<LocalDateTime> now = LocalDateTime::now;
            System.out.println(now.get());
            
            // BiFunction<T, U, R> - takes T and U, returns R
            java.util.function.BiFunction<Integer, Integer, Integer> add = 
                (a, b) -> a + b;
            System.out.println(add.apply(5, 3));  // 8
        }
    }
    
    // ============================================
    // 10. METHOD REFERENCES
    // ============================================
    
    static class MethodReferenceExamples {
        public static void demo() {
            List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
            
            // Lambda
            names.forEach(name -> System.out.println(name));
            
            // Method reference - static method
            names.forEach(System.out::println);
            
            // Method reference - instance method
            names.forEach(String::toUpperCase);
            
            // Method reference - constructor
            Function<String, StringBuilder> factory = StringBuilder::new;
            
            // Different types of method references:
            // 1. Static method: ClassName::staticMethod
            Function<String, Integer> parser = Integer::parseInt;
            
            // 2. Instance method of object: object::instanceMethod
            String prefix = "Hello ";
            Function<String, String> greeter = prefix::concat;
            
            // 3. Instance method of type: ClassName::instanceMethod
            Function<String, String> upper = String::toUpperCase;
            
            // 4. Constructor: ClassName::new
            java.util.function.Supplier<List<String>> listFactory = ArrayList::new;
        }
    }
    
    // ============================================
    // PRACTICE EXERCISES
    // ============================================
    
    /**
     * TODO: Try these exercises to practice!
     * 
     * 1. Create a Student class with name, age, and grade
     *    - Add proper encapsulation
     *    - Override toString()
     *    - Create a list of students and filter those with grade > 85
     * 
     * 2. Write a method that takes List<Integer> and returns:
     *    - Sum of all even numbers
     *    - Average of all odd numbers
     *    - List of numbers greater than 10
     * 
     * 3. Create a generic method that swaps two elements in an array
     * 
     * 4. Write a method using Stream API to:
     *    - Find the longest string in a list
     *    - Group strings by their first character
     *    - Count strings that start with vowels
     * 
     * 5. Create a custom exception for invalid email
     *    - Validate email format
     *    - Throw exception if invalid
     *    - Handle in calling code
     */
}
