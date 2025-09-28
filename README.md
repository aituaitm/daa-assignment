# Divide-and-Conquer Algorithms – Complexity Analysis

**Done by:** Aitmukasheva Akbota, SE-2425  
**Course:** Design and Analysis of Algorithms  
**Assignment:** 1

---

## 1. General Notes on Algorithm Structure

### Recursion Depth
- **MergeSort** – depth proportional to `log n` due to halving at each step.
- **QuickSort** – when implemented with smaller-partition-first recursion, the maximum depth is `O(log n)`.
- **Deterministic Select** – recursion occurs only on one side, using median-of-medians pivot, which keeps recursion under control.
- **Closest Pair of Points** – also uses divide by halves, leading to recursion depth `Θ(log n)`.

### Memory Usage
- **MergeSort** – requires an auxiliary buffer, but can reuse the same one to reduce overhead.
- **QuickSort** – in-place, minimal additional memory.
- **Deterministic Select** – works in-place, needs only constant extra memory.
- **Closest Pair** – uses `O(n)` additional storage when handling the strip.

---

## 2. Recurrence Relations and Solutions

### MergeSort
- Recurrence: `T(n) = 2T(n/2) + Θ(n)`
- Solved using **Master Theorem (Case 2)**
- Result: `T(n) = Θ(n log n)`

### QuickSort
- Expected recurrence: `T(n) = 2T(n/2) + Θ(n)` (assuming random pivot and balanced partitions in expectation).
- Solved via **Akra-Bazzi intuition**.
- Result: `E[T(n)] = Θ(n log n)`

### Deterministic Select
- Recurrence: `T(n) ≤ T(n/5) + T(7n/10) + Θ(n)`
- Balancing factor satisfies equation `(1/5)^p + (7/10)^p = 1` → solution `p < 1`.
- Result: `T(n) = Θ(n)`

### Closest Pair of Points
- Recurrence: `T(n) = 2T(n/2) + Θ(n)`
- Master Theorem Case 2 applies.
- Result: `T(n) = Θ(n log n)`

---

## 3. Performance Expectations

- **MergeSort** – predictable `Θ(n log n)`, but slightly slower due to buffer allocations.
- **QuickSort** – usually faster in practice thanks to better cache locality.
- **Deterministic Select** – linear `Θ(n)` time but with higher constant overhead.
- **Closest Pair** – `Θ(n log n)` but heavy constant factors due to geometry processing.

---

## 4. Factors Affecting Runtime

- **Cache usage** – QuickSort benefits from sequential memory access.
- **Memory allocation** – MergeSort allocates a buffer, but can reuse it.
- **Branch prediction** – randomness in QuickSort may reduce CPU prediction efficiency.
- **Garbage Collection** – minimal for QuickSort/Select, slightly more in MergeSort.

---

## 5. Running Experiments

Compile the project:
```bash
mvn clean compile
``` 

## Run experiments (example with input size 10,000):

```bash
java -cp target/classes com.akbota.daa1.ExperimentRunner 10000 output/results.csv
```
### Expected outcomes:

MergeSort – Θ(n log n) with moderate constants.

QuickSort – faster in practice, still Θ(n log n).

Select – linear but slower than QuickSort for smaller n.

Closest Pair – Θ(n log n), noticeable overhead for strip checking.

## 6. Benchmarking

Using JMH:

```bash
mvn clean package
java -jar target/benchmarks.jar
```
## Run specific benchmark:

```bash
mvn exec:java -Dexec.mainClass="org.openjdk.jmh.Main" -Dexec.args="QuickSortBenchmark"
```
7. ## Data Visualization
```bash
python3 scripts/make_plots.py output/results.csv
```

## 8. Conclusion

All four algorithms were analyzed both theoretically and with expected practical performance.

Divide-and-Conquer techniques typically yield Θ(n log n) performance except for Deterministic Select, which is linear.

Implementation details (cache, memory reuse, branch prediction) strongly affect practical results.