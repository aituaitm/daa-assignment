package com.akbota.daa1.algorithms;

import com.akbota.daa1.metrics.Metrics;
import com.akbota.daa1.util.ArrayUtil;

public class MergeSort {
    private static final int CUTOFF = 32;

    public static void sort(int[] a) {
        sort(a, new Metrics());
    }

    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length <= 1) return;
        int[] buf = new int[a.length];
        m.startTimer();
        m.pushDepth();
        try {
            sort(a, 0, a.length - 1, buf, m);
        } finally {
            m.popDepth();
            m.endTimer();
        }
    }

    private static void sort(int[] a, int l, int r, int[] buf, Metrics m) {
        if (r - l + 1 <= CUTOFF) {
            ArrayUtil.insertionSort(a, l, r, m);
            return;
        }
        int mid = (l + r) >>> 1;
        m.pushDepth();
        sort(a, l, mid, buf, m);
        sort(a, mid + 1, r, buf, m);
        m.popDepth();
        merge(a, l, mid, r, buf, m);
    }

    private static void merge(int[] a, int l, int mid, int r, int[] buf, Metrics m) {
        int i = l, j = mid + 1, k = l;
        while (i <= mid && j <= r) {
            m.incComparisons();
            if (a[i] <= a[j]) buf[k++] = a[i++];
            else buf[k++] = a[j++];
        }
        while (i <= mid) buf[k++] = a[i++];
        while (j <= r) buf[k++] = a[j++];
        for (k = l; k <= r; k++) a[k] = buf[k];
    }
}
