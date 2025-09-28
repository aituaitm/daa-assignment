package com.akbota.daa1.algorithms;

import com.akbota.daa1.metrics.Metrics;
import com.akbota.daa1.util.ArrayUtil;

import java.util.Random;

public class QuickSort {
    private static final Random RAND = new Random();
    private static final int CUTOFF = 16;

    public static void sort(int[] a) {
        sort(a, new Metrics());
    }

    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length <= 1) return;
        m.startTimer();
        ArrayUtil.shuffle(a);
        m.pushDepth();
        try {
            quicksort(a, 0, a.length - 1, m);
        } finally {
            m.popDepth();
            m.endTimer();
        }
    }

    private static void quicksort(int[] a, int l, int r, Metrics m) {
        while (l < r) {
            if (r - l + 1 <= CUTOFF) {
                ArrayUtil.insertionSort(a, l, r, m);
                return;
            }
            int p = partition(a, l, r, m);
            int leftSize = p - l;
            int rightSize = r - p;
            // recurse into smaller side
            m.pushDepth();
            if (leftSize < rightSize) {
                quicksort(a, l, p - 1, m);
                m.popDepth();
                l = p + 1;
            } else {
                quicksort(a, p + 1, r, m);
                m.popDepth();
                r = p - 1;
            }
        }
    }

    private static int partition(int[] a, int l, int r, Metrics m) {
        int pivotIndex = l + RAND.nextInt(r - l + 1);
        ArrayUtil.swap(a, pivotIndex, r, m);
        int pivot = a[r];
        int i = l - 1;
        for (int j = l; j < r; j++) {
            m.incComparisons();
            if (a[j] <= pivot) {
                i++;
                ArrayUtil.swap(a, i, j, m);
            }
        }
        ArrayUtil.swap(a, i + 1, r, m);
        return i + 1;
    }
}
