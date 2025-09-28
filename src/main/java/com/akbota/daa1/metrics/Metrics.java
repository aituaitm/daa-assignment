package com.akbota.daa1.metrics;

public class Metrics {
    private long comparisons = 0;
    private long swaps = 0;
    private int depth = 0;
    private int maxDepth = 0;
    private long startTimeNanos = 0;
    private long endTimeNanos = 0;

    public synchronized void incComparisons() { comparisons++; }
    public synchronized void incSwaps() { swaps++; }

    public synchronized void pushDepth() {
        depth++;
        if (depth > maxDepth) maxDepth = depth;
    }
    public synchronized void popDepth() {
        depth = Math.max(0, depth - 1);
    }

    public void startTimer() { startTimeNanos = System.nanoTime(); }
    public void endTimer() { endTimeNanos = System.nanoTime(); }
    public long elapsedMillis() { return (endTimeNanos - startTimeNanos) / 1_000_000; }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
    public int getMaxDepth() { return maxDepth; }

    public String toCsvLine(String algoName, int n) {
        return String.format("%s,%d,%d,%d,%d%n", algoName, n, elapsedMillis(), comparisons, maxDepth);
    }
}
