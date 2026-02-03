package com.demo;

// UPGRADED: JUnit 5 (Jupiter) imports
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

/**
 * JUnit 5 Tests - Java 17 Style
 * 
 * CHANGES FROM JAVA 11 (JUnit 4):
 * - @Before → @BeforeEach
 * - @After → @AfterEach
 * - Assert.* → Assertions.*
 * - Added @DisplayName for readable test names
 * - org.junit.* → org.junit.jupiter.api.*
 */
public class TaskProcessorTest {

    private TaskProcessor processor;

    @BeforeEach  // CHANGED from @Before
    public void setUp() {
        System.out.println("\n[SETUP] Creating TaskProcessor (Java 17 - Platform Threads)");
        processor = new TaskProcessor();
    }

    @AfterEach  // CHANGED from @After
    public void tearDown() {
        System.out.println("[CLEANUP] Shutting down\n");
        processor.shutdown();
    }

    @Test
    @DisplayName("Test: Single task should complete successfully")  // NEW in JUnit 5
    public void testSingleTask() {
        System.out.println("\n--- TEST: Single Task Processing ---");
        Task task = new Task(1, "Test Task", 1);
        System.out.println("Created: " + task);
        
        Task result = processor.processTask(task);
        
        System.out.println("Result: " + result);
        assertEquals("COMPLETED", result.result());  // Note: .result() not .getResult()
        System.out.println("✓ PASSED");
    }

    @Test
    @DisplayName("Test: Multiple tasks should all complete")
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

    @Test
    @DisplayName("Test: Record should be created correctly")
    public void testRecordCreation() {
        System.out.println("\n--- TEST: Record Creation ---");
        Task task = new Task(99, "Sample", 5);
        
        // Record uses method names without 'get' prefix
        assertEquals(99, task.id());           // .id() not .getId()
        assertEquals("Sample", task.name());   // .name() not .getName()
        assertEquals(5, task.duration());      // .duration() not .getDuration()
        assertEquals("PENDING", task.result());
        
        System.out.println("✓ PASSED - Record created correctly");
    }
}
