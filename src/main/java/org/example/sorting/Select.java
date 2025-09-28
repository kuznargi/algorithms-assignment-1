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
                return a[k]; // Базовый случай: один элемент
            }
            int pivot = medianOfMedians(a, lo, hi, metrics);
            int j = partition(a, lo, hi, pivot, metrics);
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
        return a[k]; // Для надежности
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

    private static int partition(int[] a, int lo, int hi, int pivot, MetricsTracker metrics) {
        if (lo == hi) return lo; // Базовый случай: один элемент
        int i = lo, j = hi + 1;
        // Найдем индекс опорного элемента в массиве
        int pivotIndex = lo;
        for (int k = lo; k <= hi; k++) {
            if (a[k] == pivot) {
                pivotIndex = k;
                break;
            }
        }
        swap(a, lo, pivotIndex); // Поместим pivot в начало
        while (true) {
            while (less(a[++i], pivot, metrics)) if (i == hi) break;
            while (less(pivot, a[--j], metrics)) if (j == lo) break;
            if (i >= j) break;
            swap(a, i, j);
        }
        swap(a, lo, j);
        return j;
    }

    private static void insertionSort(int[] a, int lo, int hi, MetricsTracker metrics) {
        for (int i = lo + 1; i <= hi; i++) {
            int v = a[i];
            int j = i;
            while (j > lo && less(v, a[j - 1], metrics)) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = v;
        }
    }

    private static boolean less(int v, int w, MetricsTracker metrics) {
        metrics.incrementComparisons();
        return v < w;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}