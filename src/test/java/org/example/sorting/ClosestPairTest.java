package org.example.sorting;

import org.example.metrics.MetricsTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;

public class ClosestPairTest {
    @Test
    void testSmallNValidation() {
        Random rand = new Random();
        for (int trial = 0; trial < 10; trial++) {
            int n = rand.nextInt(2000 - 3) + 3; // n от 3 до 2000
            Point[] points = new Point[n];
            for (int i = 0; i < n; i++) {
                points[i] = new Point(rand.nextDouble() * 100, rand.nextDouble() * 100);
            }
            MetricsTracker metrics = new MetricsTracker();
            double fastDist = ClosestPair.closest(points, metrics);
            double bruteDist = bruteForceAll(points, metrics);
            assertEquals(bruteDist, fastDist, 1e-6, "Trial " + trial + " failed for n=" + n);
        }
    }

    @Test
    void testTinyN() {
        Point[] points = {new Point(0, 0), new Point(1, 1)};
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        double dist = ClosestPair.closest(points, metrics);
        assertEquals(Math.sqrt(2), dist, 1e-6);
    }

    @Test
    void testDuplicates() {
        Point[] points = {new Point(0, 0), new Point(0, 0)};
        MetricsTracker metrics = new MetricsTracker();
        metrics.start();
        double dist = ClosestPair.closest(points, metrics);
        assertEquals(0.0, dist, 1e-6);
    }

    private double bruteForceAll(Point[] points, MetricsTracker metrics) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                min = Math.min(min, ClosestPair.distance(points[i], points[j], metrics));
            }
        }
        return min;
    }
}