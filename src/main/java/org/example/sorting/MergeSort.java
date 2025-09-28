package org.example.sorting;

import org.example.metrics.MetricsTracker;

public class MergeSort {
    private static final int CUTOFF = 10;

    public static void sort(int[] a, MetricsTracker metrics) {
        int[] aux = new int[a.length];
        metrics.incrementAllocations();
        sort(a, aux, 0, a.length - 1, metrics);
    }

    private static void sort(int[] a, int[] aux, int lo, int hi, MetricsTracker metrics) {
        metrics.incrementDepth();
        if (hi - lo < CUTOFF) {
            insertionSort(a, lo, hi, metrics);
            metrics.decrementDepth();
            return;
        }
        int mid = lo + (hi - lo) / 2;
        sort(a, aux, lo, mid, metrics);
        sort(a, aux, mid + 1, hi, metrics);
        if (a[mid + 1] >= a[mid]) {
            metrics.decrementDepth();
            return;
        }
        merge(a, aux, lo, mid, hi, metrics);
        metrics.decrementDepth();
    }

    private static void merge(int[] a, int[] aux, int lo, int mid, int hi, MetricsTracker metrics) {
        System.arraycopy(a, lo, aux, lo, hi - lo + 1);

        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) a[k] = aux[j++];
            else if (j > hi) a[k] = aux[i++];
            else if (less(aux[j], aux[i], metrics)) a[k] = aux[j++];
            else a[k] = aux[i++];
        }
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
}