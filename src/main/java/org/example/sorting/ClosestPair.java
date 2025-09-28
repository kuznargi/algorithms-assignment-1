package org.example.sorting;

import org.example.metrics.MetricsTracker;

import java.util.Arrays;

public class ClosestPair {
    public static double closest(Point[] points, MetricsTracker metrics) {
        metrics.start();
        Point[] px = Arrays.copyOf(points, points.length);
        metrics.incrementAllocations();
        Arrays.sort(px, (p1, p2) -> Double.compare(p1.x, p2.x));
        Point[] py = Arrays.copyOf(points, points.length);
        metrics.incrementAllocations();
        Arrays.sort(py, (p1, p2) -> Double.compare(p1.y, p2.y));
        double minDist = closestUtil(px, py, 0, points.length - 1, metrics);
        metrics.writeToCSV("metrics.csv", points.length, "ClosestPair");
        return minDist;
    }

    private static double closestUtil(Point[] px, Point[] py, int lo, int hi, MetricsTracker metrics) {
        metrics.incrementDepth();
        int n = hi - lo + 1;
        if (n <= 3) {
            double min = bruteForce(px, lo, hi, metrics);
            metrics.decrementDepth();
            return min;
        }
        int mid = lo + (hi - lo) / 2;
        Point midPoint = px[mid];


        Point[] pyLeft = new Point[mid - lo + 1];
        Point[] pyRight = new Point[hi - mid];
        metrics.incrementAllocations();
        metrics.incrementAllocations();
        int leftIdx = 0, rightIdx = 0;
        for (Point p : py) {
            if (p.x <= midPoint.x) {
                pyLeft[leftIdx++] = p;
            } else {
                pyRight[rightIdx++] = p;
            }
        }

        double dl = closestUtil(px, pyLeft, lo, mid, metrics);
        double dr = closestUtil(px, pyRight, mid + 1, hi, metrics);
        double d = Math.min(dl, dr);


        Point[] strip = new Point[n];
        int j = 0;
        for (Point p : py) {
            if (Math.abs(p.x - midPoint.x) < d) {
                strip[j++] = p;
            }
        }
        double minInStrip = stripClosest(strip, j, d, metrics);
        d = Math.min(d, minInStrip);

        metrics.decrementDepth();
        return d;
    }

    private static double stripClosest(Point[] strip, int size, double d, MetricsTracker metrics) {
        double min = d;
        for (int i = 0; i < size; i++) {
            for (int k = i + 1; k < size && (strip[k].y - strip[i].y) < min; k++) { // 7-8 neighbors
                if (k - i > 7) break; // Classic optimization
                min = Math.min(min, distance(strip[i], strip[k], metrics));
            }
        }
        return min;
    }

    private static double bruteForce(Point[] px, int lo, int hi, MetricsTracker metrics) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = lo; i <= hi; i++) {
            for (int j = i + 1; j <= hi; j++) {
                min = Math.min(min, distance(px[i], px[j], metrics));
            }
        }
        return min;
    }

    static double distance(Point p1, Point p2, MetricsTracker metrics) {
        metrics.incrementComparisons();
        double dx = p1.x - p2.x;
        double dy = p1.y - p2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}