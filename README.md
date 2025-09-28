# Design of Algorithms - Assignment 1

## Overview

This project implements several classic divide-and-conquer algorithms with safe recursion patterns. The goal is to analyze and measure the running times of these algorithms, validate their performance through the Master Theorem and Akra–Bazzi intuition, and present the results in a clean and well-documented Git history.

### Learning Goals
- Implement divide-and-conquer algorithms with safe recursion.
- Analyze running-time recurrences using the Master Theorem and Akra–Bazzi.
- Collect and report metrics (time, recursion depth, comparisons, and allocations).

## Algorithms Implemented

### 1. MergeSort (D&C, Master Case 2)
- Linear merge.
- Reusable buffer.
- Small-n cut-off (e.g., insertion sort).

### 2. QuickSort (Robust)
- Randomized pivot.
- Recursion on the smaller partition, iteration over the larger one.
- Typical bounded stack of O(log n).

### 3. Deterministic Select (Median-of-Medians, O(n))
- Group elements by 5, use the median of medians as a pivot.
- In-place partitioning.
- Recursion only on the needed side (prefer the smaller side).

### 4. Closest Pair of Points (2D, O(n log n))
- Sort points by x, recursive split.
- “Strip” check by y-order (classic 7-8 neighbor scan).

## Metrics and Analysis

### Report
The report includes:
- **Architecture Notes**: Describes how recursion depth and memory allocations are controlled.
- **Recurrence Analysis**: For each algorithm, a brief analysis using the Master Theorem or Akra–Bazzi intuition.
- **Plots**:
    - Time vs `n`.
    - Depth vs `n`.
    - Discussion on constant-factor effects (e.g., cache, garbage collection).
- **Summary**: A comparison between the theoretical analysis and measured results.

### GitHub Workflow
The project follows a structured Git workflow:
- **Branches**:
    - `main`: Only contains working releases (tagged v0.1, v1.0).
    - Feature branches: `feature/mergesort`, `feature/quicksort`, `feature/select`, `feature/closest`, `feature/metrics`.

- **Commit Storyline**:
    - `init`: Maven, JUnit5, CI setup, and README creation.
    - `feat(metrics)`: Added counters, depth tracker, and CSV writer.
    - `feat(mergesort)`: Implemented baseline with reusable buffer and cutoff.
    - `feat(quicksort)`: Improved recursion with smaller-first strategy and randomized pivot.
    - `refactor(util)`: Optimized partition, swap, shuffle, and guard functions.
    - `feat(select)`: Implemented deterministic select (Median-of-Medians).
    - `feat(closest)`: Developed the divide-and-conquer solution for closest pair.
    - `feat(cli)`: Added CLI to parse arguments, run algorithms, and emit CSV.
    - `bench(jmh)`: Benchmark harness for select vs sort comparison.
    - `docs(report)`: Added master cases, Akra-Bazzi intuition, and initial plots.
    - `fix`: Fixed edge cases (e.g., duplicates, tiny arrays).
    - `release`: Final release (v1.0).

### Testing
- **Sorting**: Correctness verified on random and adversarial arrays; ensured recursion depth is bounded (QuickSort depth ≲ ~2 * floor(log2 n) + O(1) with randomized pivot).
- **Select**: Compared results against `Arrays.sort(a)[k]` across 100 random trials.
- **Closest Pair**: Validated against O(n²) for small `n` (≤ 2000), used fast version for large `n`.

## Installation

To set up the project:

1. Clone the repository.
2. Run the following commands to set up dependencies and build the project:
   ```bash
   mvn clean install
