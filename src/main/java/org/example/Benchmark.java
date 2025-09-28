package org.example;

import org.example.metrics.MetricsTracker;
import org.example.sorting.Select;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@State(Scope.Thread)
public class Benchmark {
    private int[] data;
    private int k;

    @Setup(Level.Trial)
    public void setup() {
        Random rand = new Random();
        data = rand.ints(10000, 0, 100000).toArray();
        k = data.length / 2; // Median
    }

    @org.openjdk.jmh.annotations.Benchmark
    public int benchmarkSelect() {
        int[] copy = Arrays.copyOf(data, data.length);
        MetricsTracker metrics = new MetricsTracker();
        return Select.select(copy, k, metrics);
    }

    @org.openjdk.jmh.annotations.Benchmark
    public int benchmarkArraysSort() {
        int[] copy = Arrays.copyOf(data, data.length);
        Arrays.sort(copy);
        return copy[k];
    }

    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(Benchmark.class.getSimpleName())
                .forks(1)
                .build();
        new Runner(opt).run();
    }
}