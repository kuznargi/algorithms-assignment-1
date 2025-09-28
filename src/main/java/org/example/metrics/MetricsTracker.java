package org.example.metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class MetricsTracker {
    private long startTime;
    private final AtomicInteger recursionDepth = new AtomicInteger(0);
    private final AtomicInteger maxDepth = new AtomicInteger(0);
    private final AtomicInteger comparisons = new AtomicInteger(0);
    private final AtomicInteger allocations = new AtomicInteger(0);

    public void start() {
        startTime = System.nanoTime();
        recursionDepth.set(0);
        maxDepth.set(0);
        comparisons.set(0);
        allocations.set(0);
    }

    public void incrementDepth() { int d = recursionDepth.incrementAndGet(); if (d > maxDepth.get()) maxDepth.set(d); }
    public void decrementDepth() { recursionDepth.decrementAndGet(); }
    public void incrementComparisons() { comparisons.incrementAndGet(); }
    public void incrementAllocations() { allocations.incrementAndGet(); }

    public long getElapsedTime() { return System.nanoTime() - startTime; }
    public int getMaxDepth() { return maxDepth.get(); }
    public int getComparisons() { return comparisons.get(); }
    public int getAllocations() { return allocations.get(); }
    public int getCurrentDepth() {return recursionDepth.get();}

    public void writeToCSV(String fileName, int n, String algoName) {
        try (FileWriter w = new FileWriter(fileName, true)) {
            w.append(algoName).append(",").append(String.valueOf(n)).append(",")
                    .append(String.valueOf(getElapsedTime() / 1_000_000)).append(",")
                    .append(String.valueOf(getMaxDepth())).append(",")
                    .append(String.valueOf(getComparisons())).append(",")
                    .append(String.valueOf(getAllocations())).append("\n");
        } catch (IOException e) {
            throw new RuntimeException("Failed to write to CSV", e);
        }
    }
}