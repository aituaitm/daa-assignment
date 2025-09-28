package com.akbota.daa1.cli;

import com.akbota.daa1.algorithms.*;
import com.akbota.daa1.metrics.CsvWriter;
import com.akbota.daa1.metrics.Metrics;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Random RAND = new Random();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Алгоритмы: mergesort, quicksort, select, closest");
        System.out.print("Введите имя алгоритма: ");
        String algo = sc.nextLine().trim().toLowerCase();
        if ("closest".equals(algo)) {
            System.out.print("Введите n (кол-во точек): ");
            int n = Integer.parseInt(sc.nextLine());
            ClosestPair.Point[] pts = new ClosestPair.Point[n];
            for (int i = 0; i < n; i++) pts[i] = new ClosestPair.Point(RAND.nextDouble()*1000, RAND.nextDouble()*1000);
            Metrics m = new Metrics();
            double d = ClosestPair.closest(pts, m);
            System.out.printf("closest distance = %f, ms=%d, comps=%d, maxDepth=%d%n",
                    d, m.elapsedMillis(), m.getComparisons(), m.getMaxDepth());
            new CsvWriter(Path.of("metrics.csv")).append(m.toCsvLine("closest", n));
            return;
        }

        System.out.print("Введите n (размер массива): ");
        int n = Integer.parseInt(sc.nextLine());
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = RAND.nextInt(1_000_000);

        Metrics m = new Metrics();
        switch (algo) {
            case "mergesort":
                MergeSort.sort(a, m);
                break;
            case "quicksort":
                QuickSort.sort(a, m);
                break;
            case "select":
                System.out.print("Введите k (0-based): ");
                int k = Integer.parseInt(sc.nextLine());
                int val = Select.select(a, k, m);
                System.out.printf("k-th (k=%d) = %d%n", k, val);
                break;
            default:
                System.out.println("Неизвестный алгоритм");
                return;
        }
        System.out.printf("%s: n=%d, ms=%d, comps=%d, maxDepth=%d%n",
                algo, n, m.elapsedMillis(), m.getComparisons(), m.getMaxDepth());
        new CsvWriter(Path.of("metrics.csv")).append(m.toCsvLine(algo, n));
    }
}
