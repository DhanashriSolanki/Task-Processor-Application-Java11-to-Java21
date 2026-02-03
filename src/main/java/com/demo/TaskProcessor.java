package com.demo;

import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;

/**
 * TaskProcessor - Java 11 Style
 * Uses Fixed Thread Pool with Platform Threads (heavy, limited)
 * 
 * MIGRATION: In Java 21, replace with Virtual Threads
 */
public class TaskProcessor {

    // Java 11: Fixed thread pool with 3 PLATFORM threads
    // Platform threads are heavy (~1MB each) and limited by OS
    private static final int THREAD_COUNT = 3;
    private ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

    public Task processTask(Task task) {
        try {
            String threadInfo = Thread.currentThread().getName();
            System.out.println("  Processing: " + task.getName() + " on [" + threadInfo + "]");
            Thread.sleep(task.getDuration() * 1000);
            task.setResult("COMPLETED");
        } catch (InterruptedException e) {
            task.setResult("FAILED");
        }
        return task;
    }

    public List<Task> processAll(List<Task> tasks) {
        System.out.println("\n[Java 11] Processing " + tasks.size() + " tasks with " + THREAD_COUNT + " platform threads...\n");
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
