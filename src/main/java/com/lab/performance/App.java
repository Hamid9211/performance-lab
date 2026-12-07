package com.lab.performance;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) throws IOException {
        List<Integer> orders = new ArrayList<>();

        for (int i = 1; i <= 100_000; i++) {
            orders.add(i);
        }

        long total = calculateTotal(orders);
        System.out.println("Total Orders: " + orders.size());
        System.out.println("Sum of Order IDs: " + total);

        performCPUTask();
        performMemoryTask();
        performOptimizedMemoryTask();
        performIOTask();
        performOptimizedIOTask();
    }

    public static long calculateTotal(List<Integer> orders) {
        long total = 0;

        for (Integer order : orders) {
            total += order;
        }

        return total;
    }

    public static void performCPUTask() {
        long startTime = System.nanoTime();
        long result = 0;

        for (int i = 0; i < 100_000_000; i++) {
            result += i * 2L;
        }

        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;

        System.out.println("CPU Task Result: " + result);
        System.out.println("CPU Execution Time: " + executionTime + " ms");
    }

    public static void performMemoryTask() {
        List<String> records = new ArrayList<>();

        for (int i = 0; i < 1_000_000; i++) {
            records.add("Customer Record " + i + " - Order Processing Information");
        }

        System.out.println("Total Records: " + records.size());
    }

    public static void performOptimizedMemoryTask() {
        int totalRecords = 1_000_000;
        long checksum = 0;

        for (int i = 0; i < totalRecords; i++) {
            String record = "Customer Record " + i;
            checksum += record.hashCode();
        }

        System.out.println("Processed Records: " + totalRecords + " (checksum: " + checksum + ")");
    }

    public static void performIOTask() throws IOException {
        long startTime = System.nanoTime();

        try (FileWriter writer = new FileWriter("orders.txt")) {
            for (int i = 1; i <= 10_000; i++) {
                writer.write("Order ID: " + i + "\n");
            }
        }

        long endTime = System.nanoTime();
        System.out.println(
            "I/O Execution Time: " + (endTime - startTime) / 1_000_000.0 + " ms"
        );
    }

    public static void performOptimizedIOTask() throws IOException {
        long startTime = System.nanoTime();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("orders_optimized.txt"))) {
            for (int i = 1; i <= 10_000; i++) {
                writer.write("Order ID: " + i);
                writer.newLine();
            }
        }

        long endTime = System.nanoTime();
        System.out.println(
            "Optimized I/O Execution Time: " +
                (endTime - startTime) / 1_000_000.0 +
                " ms"
        );
    }
}
