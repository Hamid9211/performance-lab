# SE423 Performance Lab Report

## Overview

The project is a Java 17 Maven application demonstrating unit testing, CI automation, and CPU, memory, and file-I/O workloads. Maven runs the JUnit tests, and the GitHub Actions workflow builds and tests the project before executing the application in a dependent performance-check job.

## Implementation and tests

`calculateTotal` uses `long` to correctly sum 100,000 order IDs to `5,000,050,000`. Four JUnit tests cover ordinary totals, empty input, duplicate values, and the large total. `mvn clean verify` completed successfully with four tests and no failures.

The application includes a 100-million-iteration CPU task, a memory task that retains one million records, a variant that processes records without retaining the list, and normal and buffered file-writing tasks. The I/O tasks each produce 10,000 logical order records.

## Local measurements

These are actual results from one local run; they are illustrative, not controlled benchmark results.

| Metric | Observed result |
|---|---:|
| CPU task execution time | 23.9644 ms |
| Normal file-writing time | 6.9479 ms |
| Buffered file-writing time | 3.4042 ms |
| `orders.txt` size | 148,894 bytes |
| `orders_optimized.txt` size | 158,894 bytes |
| Records in each output file | 10,000 |
| Total application execution time | Not measured |
| Heap usage / allocated objects | Not measured |

Both files contain the same logical records. Their byte sizes differ because the normal writer uses `\n`, while `BufferedWriter.newLine()` uses the platform line separator.

## Bottlenecks and optimizations

- Retaining one million strings and their list references increases live memory use. Processing records without storing the collection reduces retained memory, though no heap measurements were collected.
- Unbuffered file writes can cause more frequent underlying writes. In this single run, buffered writing took less time; repeat runs under controlled conditions are needed to establish a reliable comparison.
- The CPU loop is an intentionally compute-heavy workload. Its measured time can vary with the processor, JVM warm-up, and other system activity.
- Using `long` fixes integer overflow; it is a correctness improvement, not necessarily a speed optimization.

## Profiling and remaining evidence

VisualVM CPU and memory profiles, screenshots, and measured heap utilization were not collected in this run. GitHub repository creation/publishing and screenshots of successful or intentionally failed GitHub Actions runs also remain to be completed. Do not treat the one-run timings above as before-and-after benchmark results.
