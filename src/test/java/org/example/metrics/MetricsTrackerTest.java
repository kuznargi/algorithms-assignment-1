package org.example.metrics;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class MetricsTrackerTest {
    private MetricsTracker tracker;

    @BeforeEach
    void setUp() {
        tracker = new MetricsTracker();
        tracker.start();
    }

    @Test
    void testDepthTracking() {
        tracker.incrementDepth();
        assertEquals(1, tracker.getMaxDepth(), "Max depth should increase to 1");
        assertEquals(1, tracker.getCurrentDepth(), "Current depth should be 1");
        tracker.incrementDepth();
        assertEquals(2, tracker.getMaxDepth(), "Max depth should increase to 2");
        assertEquals(2, tracker.getCurrentDepth(), "Current depth should be 2");
        tracker.decrementDepth();
        assertEquals(2, tracker.getMaxDepth(), "Max depth should remain 2 after decrement");
        assertEquals(1, tracker.getCurrentDepth(), "Current depth should decrease to 1");
    }

    @Test
    void testComparisonsAndAllocations() {
        tracker.incrementComparisons();
        tracker.incrementAllocations();
        assertEquals(1, tracker.getComparisons(), "Comparisons should be 1");
        assertEquals(1, tracker.getAllocations(), "Allocations should be 1");
    }

    @Test
    void testElapsedTime() {
        long time1 = tracker.getElapsedTime();
        try { Thread.sleep(100); } catch (InterruptedException e) { throw new RuntimeException(e); }
        long time2 = tracker.getElapsedTime();
        assertTrue(time2 > time1, "Elapsed time should increase after sleep");
    }

    @Test
    void testWriteToCSV() {
        tracker.incrementDepth();
        try {
            tracker.writeToCSV("test.csv", 10, "TestAlgo");
            assertTrue(new File("test.csv").exists(), "CSV file should be created");
        } catch (RuntimeException e) {
            fail("Writing to CSV failed: " + e.getMessage());
        }
    }
}