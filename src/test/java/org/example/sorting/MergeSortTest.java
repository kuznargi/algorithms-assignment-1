package org.example.sorting;

import org.example.metrics.MetricsTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import java.util.Random;

public class MergeSortTest {
    @Test
    void testRandomArray() {
        int[] a = new Random().ints(100, 0, 1000).toArray();
        int[] expected = Arrays.copyOf(a, a.length);
        Arrays.sort(expected);
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        MergeSort.sort(a, metrics);
        assertArrayEquals(expected, a);
    }

    @Test
    void testAdversarialSorted() {
        int[] a = new int[100];
        for (int i = 0; i < 100; i++) a[i] = i;
        int[] expected = Arrays.copyOf(a, a.length);
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        MergeSort.sort(a, metrics);
        assertArrayEquals(expected, a);
    }

    @Test
    void testAdversarialReverse() {
        int[] a = new int[100];
        for (int i = 0; i < 100; i++) a[i] = 99 - i;
        int[] expected = Arrays.copyOf(a, a.length);
        Arrays.sort(expected);
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        MergeSort.sort(a, metrics);
        assertArrayEquals(expected, a);
    }

    @Test
    void testTinyArray() {
        int[] a = {1};
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        MergeSort.sort(a, metrics);
        assertArrayEquals(new int[]{1}, a);
    }

    @Test
    void testDuplicates() {
        int[] a = {5, 5, 5, 5};
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        MergeSort.sort(a, metrics);
        assertArrayEquals(new int[]{5, 5, 5, 5}, a);
    }
}