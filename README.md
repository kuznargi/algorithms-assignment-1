# Assignment 1: Divide-and-Conquer Algorithms

## Learning Goals
- Implement classic divide-and-conquer algorithms with safe recursion patterns.
- Analyze running-time recurrences using Master Theorem (3 cases) and Akra-Bazzi intuition; validate with measurements.
- Collect metrics (time, recursion depth, comparisons/allocations) and communicate results via a short report and clean Git history.

## Algorithms (40%)
1. **MergeSort (D&C, Master Case 2)**
    - Linear merge.
    - Reusable buffer.
    - Small-n cut-off (e.g., insertion sort).
2. **QuickSort (robust)**
    - Randomized pivot.
    - Recurse on the smaller partition, iterate over the larger one (bounded stack ≈ O(log n) typical).
3. **Deterministic Select (Median-of-Medians, O(n))**
    - Group by 5, median of medians as pivot, in-place partition.
    - Recurse only into the needed side (and prefer recursing into the smaller side).
4. **Closest Pair of Points (2D, O(n log n))**
    - Sort by x, recursive split, “strip” check by y order (classic 7-8 neighbor scan).

## Report (30%)

### Architecture Notes
This section describes how recursion depth and allocations are controlled in the implemented algorithms:
- **MergeSort**: Uses a reusable buffer to avoid repeated array allocations and a small-n cut-off (insertion sort for arrays < 10) to limit recursion depth.
- **QuickSort**: Employs smaller-first recursion and a randomized pivot to ensure bounded stack depth (~O(log n)).
- **Deterministic Select**: Recurses only on the needed partition, preferring the smaller side, with in-place operations to minimize allocations.
- **Closest Pair**: Limits recursion depth by splitting along x-coordinates and uses a strip check with a fixed neighbor scan (7-8 points).
<!-- TODO: Update with specific implementation details after coding. -->

### Recurrence Analysis
- **MergeSort**: The recurrence is T(n) = 2T(n/2) + O(n), which falls under Master Theorem Case 2 (a = 2, b = 2, f(n) = O(n)). Since n^log_b(a) = n and f(n) = O(n), the solution is Θ(n log n). The reusable buffer and cut-off further optimize constant factors.
- **QuickSort**: With randomized pivot, the average-case recurrence is T(n) = T(n/2) + T(n/2) + O(n) ≈ 2T(n/2) + O(n). Using Master Theorem Case 2, this yields Θ(n log n), with stack depth bounded by O(log n) due to smaller-first recursion.
- **Deterministic Select**: The recurrence T(n) = T(n/5) + T(7n/10) + O(n) reflects the divide step (median-of-medians) and partitioning. Akra-Bazzi method applies, with p ≈ 1, leading to O(n) time complexity.
- **Closest Pair**: The recurrence T(n) = 2T(n/2) + O(n) arises from splitting and strip checks. Master Theorem Case 2 gives Θ(n log n), validated by the 7-8 neighbor scan limiting the linear work.
<!-- TODO: Refine with exact measurements and intuition after testing. -->

### Plots
- **Time vs. n**: Plots will show runtime (in milliseconds) versus input size n for each algorithm.
- **Depth vs. n**: Plots will illustrate recursion depth versus n, verifying bounded behavior (e.g., O(log n) for QuickSort).
- **Discussion**: Constant-factor effects such as cache efficiency, garbage collection (GC), and small-n cut-offs will be analyzed. For instance, MergeSort's reusable buffer may reduce GC overhead, while QuickSort's randomized pivot minimizes cache misses on adversarial inputs.
<!-- TODO: Add CSV data and generated plots (e.g., time vs n, depth vs n) after benchmarking. -->

### Summary
This section will compare theoretical recurrence results with measured performance:
- MergeSort: Expected Θ(n log n), with measurements to confirm.
- QuickSort: Expected Θ(n log n) average case, with depth ~2*log2(n) + O(1).
- Deterministic Select: Expected O(n), to be validated against Arrays.sort.
- Closest Pair: Expected Θ(n log n), with O(n²) validation on small n.
<!-- TODO: Update with actual alignment/mismatch after running benchmarks. -->

## GitHub Workflow (issues, branches, commits) (20%)
### Branches
- `main` — only working releases (tag v0.1, v1.0).
- `feature/mergesort`, `feature/quicksort`, `feature/select`, `feature/closest`, `feature/metrics`.

### Commit Storyline
- `init: maven, junit5, ci, readme`
- `feat(metrics): counters, depth tracker, CSV writer`
- `feat(mergesort): baseline + reuse buffer + cutoff + tests`
- `feat(quicksort): smaller-first recursion, randomized pivot + tests`
- `refactor(util): partition, swap, shuffle, guards`
- `feat(select): deterministic select (MoM5) + tests`
- `feat(closest): divide-and-conquer implementation + tests`
- `feat(cli): parse args, run algos, emit CSV`
- `bench(jmh): harness for select vs sort`
- `docs(report): master cases & AB intuition, initial plots`
- `fix: edge cases (duplicates, tiny arrays)`
- `release: v1.0`

## Testing (10%)
- **Sorting (MergeSort & QuickSort)**:
    - Correctness on random and adversarial arrays.
    - Verify recursion depth is bounded (QS depth ≲ ~2*floor(log2 n) + O(1) under randomized pivot).
- **Select**: Compare result with `Arrays.sort(a)[k]` across 100 random trials.
- **Closest Pair**: Validate against O(n²) on small n (≤ 2000); use only the fast version on large n.

## Additional Notes
- All code is implemented in Java using Maven and JUnit5.
- Metrics are collected in `metrics.csv` for plotting.
- Benchmarks use JMH for performance validation.

## Detailed Report
https://drive.google.com/file/d/1NB4xVt-W0Z19VisPBgK7DAzZ-Uja7blM/view?usp=sharing
