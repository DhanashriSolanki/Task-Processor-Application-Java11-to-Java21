package com.demo;

/**
 * Task model - Java 17 Style using RECORD
 * 
 * UPGRADED FROM JAVA 11:
 * - Removed: class with private fields, constructor, getters
 * - Added: Record (single line!)
 * 
 * Record automatically provides:
 * - Constructor
 * - Getters (id(), name(), duration())
 * - equals(), hashCode(), toString()
 * 
 * Note: Records are IMMUTABLE, so we use a wrapper for mutable 'result'
 */
public record Task(int id, String name, int duration, String result) {
    
    // Compact constructor with default result
    public Task(int id, String name, int duration) {
        this(id, name, duration, "PENDING");
    }
    
    // Create a new Task with updated result (since Records are immutable)
    public Task withResult(String newResult) {
        return new Task(id, name, duration, newResult);
    }
    
    @Override
    public String toString() {
        return "Task #" + id + " [" + name + "] - " + result;
    }
}
