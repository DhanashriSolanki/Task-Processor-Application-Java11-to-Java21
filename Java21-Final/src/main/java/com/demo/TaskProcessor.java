package com.demo;

import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;

/**
 * TaskProcessor - Java 21 Style with VIRTUAL THREADS
 * 
 * MAJOR UPGRADE FROM JAVA 11/17:
 * - BEFORE: Executors.newFixedThreadPool(3)     → Only 3 platform threads
 * - AFTER:  Executors.newVirtualThreadPerTaskExecutor() → Unlimited virtual threads!
 * 
 * BENEFITS OF VIRTUAL THREADS:
 * - Lightweight (~1KB vs ~1MB for platform threads)
 * - Can create millions of them
 * - No thread pool size limit
 * - Better for I/O-bound tasks
 * - Simpler code, same performance as async
 */
public class TaskProcessor {

    // UPGRADED: Virtual Thread Executor (one virtual thread per task!)
    // No need to specify thread count - creates as many as needed
    private ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

    public Task processTask(Task task) {
        try {
            // Show that we're using virtual threads
            Thread currentThread = Thread.currentThread();
            String threadInfo = currentThread.isVirtual() 
                ? "Virtual Thread" 
                : "Platform Thread";
            
            System.out.println("  Processing: " + task.name() + " on [" + threadInfo + "]");
            Thread.sleep(task.duration() * 1000);
            return task.withResult("COMPLETED");
        } catch (InterruptedException e) {
            return task.withResult("FAILED");
        }
    }

    public List<Task> processAll(List<Task> tasks) {
        System.out.println("\n[Java 21] Processing " + tasks.size() + " tasks with VIRTUAL THREADS...");
        System.out.println("(Each task gets its own lightweight virtual thread!)\n");
        long start = System.currentTimeMillis();

        List<Task> results = new ArrayList<>();
        List<Callable<Task>> callables = new ArrayList<>();

        for (Task task : tasks) {
            callables.add(() -> processTask(task));
        }

        try {
            // Each task runs on its own virtual thread simultaneously!
            List<Future<Task>> futures = executor.invokeAll(callables);
            for (Future<Task> f : futures) {
                results.add(f.get());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        long end = System.currentTimeMillis();
        System.out.println("\nCompleted in " + (end - start) + " ms");
        System.out.println("(All " + tasks.size() + " tasks ran in parallel on virtual threads!)");
        return results;
    }

    public void shutdown() {
        executor.shutdown();
    }
}
