package com.demo;

import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;

/**
 * TaskProcessor - Java 17 Style
 * Still uses Fixed Thread Pool (same as Java 11)
 * 
 * CHANGES FROM JAVA 11:
 * - Updated to work with Record (immutable Task)
 * - Uses task.withResult() instead of task.setResult()
 * 
 * NEXT MIGRATION (Java 21): Replace with Virtual Threads
 */
public class TaskProcessor {

    // Still using platform threads (will change in Java 21)
    private static final int THREAD_COUNT = 3;
    private ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

    public Task processTask(Task task) {
        try {
            String threadInfo = Thread.currentThread().getName();
            System.out.println("  Processing: " + task.name() + " on [" + threadInfo + "]");
            Thread.sleep(task.duration() * 1000);
            // CHANGED: Records are immutable, so create new Task with updated result
            return task.withResult("COMPLETED");
        } catch (InterruptedException e) {
            return task.withResult("FAILED");
        }
    }

    public List<Task> processAll(List<Task> tasks) {
        System.out.println("\n[Java 17] Processing " + tasks.size() + " tasks with " + THREAD_COUNT + " platform threads...\n");
        long start = System.currentTimeMillis();

        List<Task> results = new ArrayList<>();
        List<Callable<Task>> callables = new ArrayList<>();

        for (Task task : tasks) {
            callables.add(() -> processTask(task));
        }

        try {
            List<Future<Task>> futures = executor.invokeAll(callables);
            for (Future<Task> f : futures) {
                results.add(f.get());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        long end = System.currentTimeMillis();
        System.out.println("\nCompleted in " + (end - start) + " ms");
        return results;
    }

    public void shutdown() {
        executor.shutdown();
    }
}
