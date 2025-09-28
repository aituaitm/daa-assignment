package com.akbota.daa1;

import com.akbota.daa1.algorithms.Select;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SelectTest {
    @Test
    public void testRandom() {
        int n = 500;
        int[] a = new int[n];
        Random r = new Random(44);
        for (int i = 0; i < n; i++) a[i] = r.nextInt(10000);
        int k = 17;
        int[] b = Arrays.copyOf(a, a.length);
        Arrays.sort(b);
        int expected = b[k];
        int actual = Select.select(a, k);
        assertEquals(expected, actual);
    }
}
