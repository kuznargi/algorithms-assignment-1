package org.example.sorting;

import org.example.metrics.MetricsTracker;

public class Select {
    public static int select(int[] a, int k, MetricsTracker metrics) {
        metrics.start();
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            metrics.incrementDepth();
            if (lo == hi) {
                metrics.decrementDepth();
                metrics.writeToCSV("metrics.csv", a.length, "Select");
                return a[k];
            }
            int pivot = medianOfMedians(a, lo, hi, metrics);
            int j = Utils.partition(a, lo, hi, pivot, metrics);
            if (j == k) {
                metrics.decrementDepth();
                metrics.writeToCSV("metrics.csv", a.length, "Select");
                return a[k];
            } else if (j > k) {
                hi = j - 1;
            } else {
                lo = j + 1;
            }
            metrics.decrementDepth();
        }
        metrics.writeToCSV("metrics.csv", a.length, "Select");
        return a[k];
    }

    private static int medianOfMedians(int[] a, int lo, int hi, MetricsTracker metrics) {
        if (hi - lo < 5) {
            insertionSort(a, lo, hi, metrics);
            return a[lo + (hi - lo) / 2];
        }
        int groupCount = (hi - lo + 4) / 5;
        int[] medians = new int[groupCount];
        metrics.incrementAllocations();
        for (int i = 0; i < groupCount; i++) {
            int start = lo + i * 5;
            int end = Math.min(start + 4, hi);
            insertionSort(a, start, end, metrics);
            medians[i] = a[start + (end - start) / 2];
        }
        return select(medians, medians.length / 2, metrics);
    }

    private static void insertionSort(int[] a, int lo, int hi, MetricsTracker metrics) {
        for (int i = lo + 1; i <= hi; i++) {
            int v = a[i];
            int j = i;
            while (j > lo && Utils.less(v, a[j - 1], metrics)) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = v;
        }
    }
}