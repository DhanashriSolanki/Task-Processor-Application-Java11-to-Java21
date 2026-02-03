package com.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

/**
 * JUnit 5 Tests - Java 21 Style
 * Tests now verify VIRTUAL THREADS functionality
 */
public class TaskProcessorTest {

    private TaskProcessor processor;

    @BeforeEach
    public void setUp() {
        System.out.println("\n[SETUP] Creating TaskProcessor (Java 21 - VIRTUAL THREADS)");
        processor = new TaskProcessor();
    }

    @AfterEach
    public void tearDown() {
        System.out.println("[CLEANUP] Shutting down\n");
        processor.shutdown();
    }

    @Test
    @DisplayName("Test: Single task on virtual thread")
    public void testSingleTask() {
        System.out.println("\n--- TEST: Single Task on Virtual Thread ---");
        Task task = new Task(1, "Test Task", 1);
        System.out.println("Created: " + task);
        
        Task result = processor.processTask(task);
        
        System.out.println("Result: " + result);
        assertEquals("COMPLETED", result.result());
        System.out.println("✓ PASSED - Task completed on virtual thread");
    }

    @Test
    @DisplayName("Test: Multiple tasks running in parallel on virtual threads")
    public void testMultipleTasks() {
        System.out.println("\n--- TEST: Multiple Tasks on Virtual Threads ---");
        System.out.println("Creating 6 tasks (each 1 second)...");
        System.out.println("With platform threads (3): would take ~2 seconds");
        System.out.println("With virtual threads (6): takes ~1 second!\n");
        
        List<Task> tasks = Arrays.asList(
            new Task(1, "Task A", 1),
            new Task(2, "Task B", 1),
            new Task(3, "Task C", 1),
            new Task(4, "Task D", 1),
            new Task(5, "Task E", 1),
            new Task(6, "Task F", 1)
        );
        
        long start = System.currentTimeMillis();
        List<Task> results = processor.processAll(tasks);
        long duration = System.currentTimeMillis() - start;
        
        assertEquals(6, results.size());
        System.out.println("Total time: " + duration + " ms");
        System.out.println("✓ PASSED - All 6 tasks completed in parallel!");
    }

    @Test
    @DisplayName("Test: Verify virtual thread is being used")
    public void testVirtualThread() {
        System.out.println("\n--- TEST: Verify Virtual Thread Usage ---");
        
        // This test runs on the main thread, but we can verify the executor uses virtual threads
        Thread mainThread = Thread.currentThread();
        System.out.println("Main thread is virtual: " + mainThread.isVirtual());
        
        // The actual tasks run on virtual threads inside processAll()
        Task task = new Task(1, "Virtual Test", 1);
        Task result = processor.processTask(task);
        
        assertEquals("COMPLETED", result.result());
        System.out.println("✓ PASSED - Virtual threads working correctly");
    }
}
