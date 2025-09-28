package com.akbota.daa1.algorithms;

import com.akbota.daa1.metrics.Metrics;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {
    public static class Point { public final double x, y; public Point(double x, double y){ this.x=x; this.y=y; } }

    public static double closest(Point[] pts) {
        return closest(pts, new Metrics());
    }

    public static double closest(Point[] pts, Metrics m) {
        if (pts == null || pts.length < 2) return Double.POSITIVE_INFINITY;
        Point[] px = Arrays.copyOf(pts, pts.length);
        Arrays.sort(px, Comparator.comparingDouble(p -> p.x));
        Point[] aux = new Point[px.length];
        m.startTimer();
        double ans;
        m.pushDepth();
        try {
            ans = rec(px, aux, 0, px.length - 1, m);
        } finally {
            m.popDepth();
            m.endTimer();
        }
        return ans;
    }

    private static double rec(Point[] px, Point[] aux, int l, int r, Metrics m) {
        if (r - l <= 3) {
            double best = Double.POSITIVE_INFINITY;
            for (int i = l; i <= r; i++) for (int j = i + 1; j <= r; j++) {
                m.incComparisons();
                best = Math.min(best, dist(px[i], px[j]));
            }
            Arrays.sort(px, l, r + 1, Comparator.comparingDouble(p -> p.y));
            return best;
        }
        int mid = (l + r) >>> 1;
        double midx = px[mid].x;
        double dl = rec(px, aux, l, mid, m);
        double dr = rec(px, aux, mid + 1, r, m);
        double d = Math.min(dl, dr);

        int i = l, j = mid + 1, k = l;
        while (i <= mid && j <= r) {
            if (px[i].y < px[j].y) aux[k++] = px[i++];
            else aux[k++] = px[j++];
        }
        while (i <= mid) aux[k++] = px[i++];
        while (j <= r) aux[k++] = px[j++];
        System.arraycopy(aux, l, px, l, r - l + 1);

        Point[] strip = new Point[r - l + 1];
        int sz = 0;
        for (int t = l; t <= r; t++) {
            if (Math.abs(px[t].x - midx) < d) strip[sz++] = px[t];
        }
        for (int a = 0; a < sz; a++) {
            for (int b = a + 1; b < sz && (strip[b].y - strip[a].y) < d; b++) {
                m.incComparisons();
                d = Math.min(d, dist(strip[a], strip[b]));
            }
        }
        return d;
    }

    private static double dist(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.hypot(dx, dy);
    }
}
