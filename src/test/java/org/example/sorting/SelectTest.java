package org.example.sorting;

import org.example.metrics.MetricsTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;

public class SelectTest {
    @Test
    void testSelect100Trials() {
        Random rand = new Random();
        for (int trial = 0; trial < 100; trial++) {
            int n = rand.nextInt(100) + 1; // n от 1 до 100
            int[] a = rand.ints(n, 0, 1000).toArray();
            int[] copy = a.clone();
            int k = rand.nextInt(n);
            MetricsTracker metrics = new MetricsTracker();
            int result = Select.select(a, k, metrics);
            java.util.Arrays.sort(copy);
            assertEquals(copy[k], result, "Trial " + trial + " failed for k=" + k + ", n=" + n);
        }
    }


    @Test
    void testDuplicates() {
        int[] a = {3, 3, 3, 3};
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        int result = Select.select(a, 2, metrics); // Любой k в диапазоне [0, 3]
        assertEquals(3, result);
    }

    @Test
    void testEdgeCaseSingleElement() {
        int[] a = {5};
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        int result = Select.select(a, 0, metrics);
        assertEquals(5, result);
    }
}