package com.demo;

/**
 * Task model class - Java 11 Style
 * Uses traditional class with getters/setters
 * 
 * MIGRATION: In Java 17+, convert to Record
 */
public class Task {
    
    private int id;
    private String name;
    private int duration;
    private String result;

    public Task(int id, String name, int duration) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.result = "PENDING";
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getDuration() { return duration; }
    public String getResult() { return result; }

    // Setter
    public void setResult(String result) { this.result = result; }

    @Override
    public String toString() {
        return "Task #" + id + " [" + name + "] - " + result;
    }
}
