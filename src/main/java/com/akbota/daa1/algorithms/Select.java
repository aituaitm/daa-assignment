package com.akbota.daa1.algorithms;

import com.akbota.daa1.metrics.Metrics;
import com.akbota.daa1.util.ArrayUtil;

public class Select {
    public static int select(int[] a, int k) {
        return select(a, k, new Metrics());
    }

    public static int select(int[] a, int k, Metrics m) {
        if (a == null || k < 0 || k >= a.length) throw new IllegalArgumentException();
        m.startTimer();
        m.pushDepth();
        try {
            return select(a, 0, a.length - 1, k, m);
        } finally {
            m.popDepth();
            m.endTimer();
        }
    }

    private static int select(int[] a, int l, int r, int k, Metrics m) {
        while (true) {
            if (l == r) return a[l];
            int pivotIndex = medianOfMedians(a, l, r, m);
            pivotIndex = partitionAroundPivot(a, l, r, pivotIndex, m);
            int rank = pivotIndex - l;
            if (k == rank) return a[pivotIndex];
            else if (k < rank) r = pivotIndex - 1;
            else { k = k - rank - 1; l = pivotIndex + 1; }
        }
    }

    private static int partitionAroundPivot(int[] a, int l, int r, int pivotIndex, Metrics m) {
        int pivotValue = a[pivotIndex];
        int tmp = a[pivotIndex]; a[pivotIndex] = a[r]; a[r] = tmp; m.incSwaps();
        int store = l;
        for (int i = l; i < r; i++) {
            m.incComparisons();
            if (a[i] < pivotValue) {
                tmp = a[store]; a[store] = a[i]; a[i] = tmp; m.incSwaps();
                store++;
            }
        }
        tmp = a[store]; a[store] = a[r]; a[r] = tmp; m.incSwaps();
        return store;
    }

    private static int medianOfMedians(int[] a, int l, int r, Metrics m) {
        int n = r - l + 1;
        if (n < 5) {
            insertionSortAndReturnMedianIndex(a, l, r, m);
            return l + (n - 1) / 2;
        }
        int numMedians = 0;
        for (int i = l; i <= r; i += 5) {
            int subR = Math.min(i + 4, r);
            insertionSortAndReturnMedianIndex(a, i, subR, m);
            int medianIdx = i + (subR - i) / 2;
            int tmp = a[l + numMedians]; a[l + numMedians] = a[medianIdx]; a[medianIdx] = tmp; m.incSwaps();
            numMedians++;
        }
        return selectIndex(a, l, l + numMedians - 1, l + numMedians / 2, m);
    }

    private static int selectIndex(int[] a, int l, int r, int kIndex, Metrics m) {
        int k = kIndex - l;
        while (true) {
            if (l == r) return l;
            int pivot = medianOfMedians(a, l, r, m);
            int pivotPos = partitionAroundPivot(a, l, r, pivot, m);
            int rank = pivotPos - l;
            if (k == rank) return pivotPos;
            else if (k < rank) r = pivotPos - 1;
            else { k = k - rank - 1; l = pivotPos + 1; }
        }
    }

    private static void insertionSortAndReturnMedianIndex(int[] a, int l, int r, Metrics m) {
        for (int i = l + 1; i <= r; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= l) {
                m.incComparisons();
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else break;
            }
            a[j + 1] = key;
        }
    }
}
