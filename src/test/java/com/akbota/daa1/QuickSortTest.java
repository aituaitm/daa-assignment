package com.akbota.daa1;

import com.akbota.daa1.algorithms.QuickSort;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class QuickSortTest {
    @Test
    public void testRandom() {
        int n = 1000;
        int[] a = new int[n];
        Random r = new Random(43);
        for (int i = 0; i < n; i++) a[i] = r.nextInt();
        int[] b = Arrays.copyOf(a, a.length);
        QuickSort.sort(a);
        Arrays.sort(b);
        assertArrayEquals(b, a);
    }
}
