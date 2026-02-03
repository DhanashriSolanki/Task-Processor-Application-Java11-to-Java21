package com.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main Application - Java 17 Version
 * 
 * CHANGES FROM JAVA 11:
 * - Works with Record-based Task
 */
public class App {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  TASK PROCESSOR - Java " + System.getProperty("java.version"));
        System.out.println("  Version: Java 17 (Intermediate)");
        System.out.println("  Features: Records, JUnit 5");
        System.out.println("==========================================\n");

        Scanner scanner = new Scanner(System.in);
        TaskProcessor processor = new TaskProcessor();
        List<Task> tasks = new ArrayList<>();
        int taskId = 1;

        System.out.println("Enter tasks (type 'done' to process):\n");

        while (true) {
            System.out.print("Task name (or 'done'): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Duration (seconds): ");
            int duration;
            try {
                duration = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                duration = 1;
            }

            // Using Record constructor
            tasks.add(new Task(taskId++, name, duration));
            System.out.println("Added: Task #" + (taskId - 1) + "\n");
        }

        if (!tasks.isEmpty()) {
            List<Task> results = processor.processAll(tasks);

            System.out.println("\n========== RESULTS ==========");
            for (Task t : results) {
                System.out.println(t);
            }
            System.out.println("==============================");
        } else {
            System.out.println("No tasks to process.");
        }

        processor.shutdown();
        scanner.close();
    }
}
