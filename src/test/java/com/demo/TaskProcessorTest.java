package com.demo;

// JUnit 4 imports
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;

/**
 * JUnit 4 Tests - Java 11 Style
 * 
 * MIGRATION: In Java 17+, upgrade to JUnit 5
 */
public class TaskProcessorTest {

    private TaskProcessor processor;

    @Before  // JUnit 4 annotation
    public void setUp() {
        System.out.println("\n[SETUP] Creating TaskProcessor (Java 11 - Platform Threads)");
        processor = new TaskProcessor();
    }

    @After  // JUnit 4 annotation
    public void tearDown() {
        System.out.println("[CLEANUP] Shutting down\n");
        processor.shutdown();
    }

    @Test
    public void testSingleTask() {
        System.out.println("\n--- TEST: Single Task Processing ---");
        Task task = new Task(1, "Test Task", 1);
        System.out.println("Created: " + task);
        
        Task result = processor.processTask(task);
        
        System.out.println("Result: " + result);
        assertEquals("COMPLETED", result.getResult());
        System.out.println("✓ PASSED");
    }

    @Test
    public void testMultipleTasks() {
        System.out.println("\n--- TEST: Multiple Tasks Processing ---");
        List<Task> tasks = Arrays.asList(
            new Task(1, "Task A", 1),
            new Task(2, "Task B", 1),
            new Task(3, "Task C", 1)
        );
        
        List<Task> results = processor.processAll(tasks);
        
        assertEquals(3, results.size());
        System.out.println("✓ PASSED - All 3 tasks completed");
    }
}
