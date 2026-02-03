package com.demo;

/**
 * Task model - Java 21 Style using RECORD
 * (Same as Java 17 - Records work great!)
 */
public record Task(int id, String name, int duration, String result) {
    
    public Task(int id, String name, int duration) {
        this(id, name, duration, "PENDING");
    }
    
    public Task withResult(String newResult) {
        return new Task(id, name, duration, newResult);
    }
    
    @Override
    public String toString() {
        return "Task #" + id + " [" + name + "] - " + result;
    }
}
