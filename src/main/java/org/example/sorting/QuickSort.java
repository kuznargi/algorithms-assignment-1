package org.example.sorting;

import org.example.metrics.MetricsTracker;

import java.util.Random;

public class QuickSort {
    private static final Random RAND = new Random();
    private static final int CUTOFF = 10; // Cut-off для маленьких подмассивов

    public static void sort(int[] a, MetricsTracker metrics) {
        Utils.shuffle(a, metrics); // Рандомизация для избежания худшего случая
        metrics.incrementAllocations(); // Минимальная аллокация для шейпа
        sort(a, 0, a.length - 1, metrics);
    }

    private static void sort(int[] a, int lo, int hi, MetricsTracker metrics) {
        metrics.incrementDepth();
        while (lo < hi) {
            if (hi - lo < CUTOFF) {
                insertionSort(a, lo, hi, metrics);
                metrics.decrementDepth();
                return;
            }
            int lt = lo, gt = hi;
            int pivotIdx = lo + RAND.nextInt(hi - lo + 1);
            Utils.swap(a, lo, pivotIdx); // Помещаем pivot в начало
            int pivot = a[lo];
            int i = lo;

            // 3-way partitioning
            while (i <= gt) {
                int cmp = Utils.less(a[i], pivot, metrics) ? -1 : Utils.less(pivot, a[i], metrics) ? 1 : 0;
                if (cmp < 0) Utils.swap(a, lt++, i++);
                else if (cmp > 0) Utils.swap(a, i, gt--);
                else i++;
            }

            // Рекурсия на меньшей части, итерация на большей
            int leftSize = lt - lo;
            int rightSize = hi - gt;
            if (leftSize <= rightSize) {
                sort(a, lo, lt - 1, metrics); // Рекурсия на меньшей левой
                lo = gt + 1; // Итерация на правой (без рекурсии)
            } else {
                sort(a, gt + 1, hi, metrics); // Рекурсия на меньшей правой
                hi = lt - 1; // Итерация на левой
            }
        }
        metrics.decrementDepth();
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