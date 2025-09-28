package org.example;

import org.example.metrics.MetricsTracker;
import org.example.sorting.*;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java Main <algo> <n>");
            System.exit(1);
        }
        String algo = args[0].toLowerCase();
        int n = Integer.parseInt(args[1]);

        MetricsTracker metrics = new MetricsTracker();
        metrics.start();

        if (algo.equals("mergesort")) {
            int[] a = new Random().ints(n, 0, 1000).toArray();
            MergeSort.sort(a, metrics);
        } else if (algo.equals("quicksort")) {
            int[] a = new Random().ints(n, 0, 1000).toArray();
            QuickSort.sort(a, metrics);
        } else if (algo.equals("select")) {
            int[] a = new Random().ints(n, 0, 1000).toArray();
            int k = n / 2; // Median
            Select.select(a, k, metrics);
        } else if (algo.equals("closestpair")) {
            Point[] points = new Point[n];
            Random rand = new Random();
            for (int i = 0; i < n; i++) {
                points[i] = new Point(rand.nextDouble() * 100, rand.nextDouble() * 100);
            }
            ClosestPair.closest(points, metrics);
        } else {
            System.out.println("Unknown algorithm: " + algo);
            System.exit(1);
        }

        metrics.writeToCSV("metrics.csv", n, algo.toUpperCase());
        System.out.println("Metrics written to metrics.csv");
    }
}