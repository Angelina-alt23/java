package com.example.orders.sync;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class OrderTaskRunner implements AutoCloseable {
    private final ExecutorService executor;

    public OrderTaskRunner(int threadCount) {
        if (threadCount < 1) throw new IllegalArgumentException("Thread count must be at least 1");
        this.executor = Executors.newFixedThreadPool(threadCount);
    }
    public void submit(Runnable task) { executor.submit(task); }

    @Override public void close() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) executor.shutdownNow();
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
