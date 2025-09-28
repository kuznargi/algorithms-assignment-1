package org.example.sorting;

import org.example.metrics.MetricsTracker;

import java.util.Random;

public class QuickSort {
    private static final Random RAND = new Random();

    public static void sort(int[] a, MetricsTracker metrics) {
        shuffle(a, metrics);
        metrics.incrementAllocations();
        sort(a, 0, a.length - 1, metrics);
    }

    private static void sort(int[] a, int lo, int hi, MetricsTracker metrics) {
        metrics.incrementDepth();
        if (lo >= hi) {
            metrics.decrementDepth();
            return;
        }
        int lt = lo, gt = hi;
        int pivot = a[lo + RAND.nextInt(hi - lo + 1)]; // Randomized pivot
        int i = lo;
        while (i <= gt) {
            if (less(a[i], pivot, metrics)) {
                swap(a, lt++, i++);
            } else if (less(pivot, a[i], metrics)) {
                swap(a, i, gt--);
            } else {
                i++;
            }
        }
        // Recurse on the smaller partition, iterate on the larger
        if (lt - lo <= hi - gt) {
            sort(a, lo, lt - 1, metrics); // Smaller left
            sort(a, gt + 1, hi, metrics); // Iterate right if larger
        } else {
            sort(a, gt + 1, hi, metrics); // Smaller right
            sort(a, lo, lt - 1, metrics); // Iterate left if larger
        }
        metrics.decrementDepth();
    }

    private static void shuffle(int[] a, MetricsTracker metrics) {
        for (int i = a.length - 1; i > 0; i--) {
            int j = RAND.nextInt(i + 1);
            swap(a, i, j);
        }
    }

    private static boolean less(int v, int w, MetricsTracker metrics) {
        metrics.incrementComparisons();
        return v < w;
    }

    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}