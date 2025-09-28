package org.example.sorting;

import org.example.metrics.MetricsTracker;

import java.util.Random;

public class Utils {
    public static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static void shuffle(int[] a, MetricsTracker metrics) {
        Random rand = new Random();
        for (int i = a.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            swap(a, i, j);
        }
    }

    public static int partition(int[] a, int lo, int hi, int pivot, MetricsTracker metrics) {
        int i = lo, j = hi + 1;
        // Найдем индекс опорного элемента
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

    public static boolean less(int v, int w, MetricsTracker metrics) {
        metrics.incrementComparisons();
        return v < w;
    }
}