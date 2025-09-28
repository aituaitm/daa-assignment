package com.akbota.daa1;

import com.akbota.daa1.algorithms.ClosestPair;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClosestPairTest {
    @Test
    public void smallBruteForce() {
        ClosestPair.Point[] pts = new ClosestPair.Point[]{
                new ClosestPair.Point(0,0),
                new ClosestPair.Point(1,1),
                new ClosestPair.Point(3,4),
                new ClosestPair.Point(0.5, 0.6)
        };
        double fast = ClosestPair.closest(pts);
        double best = Double.POSITIVE_INFINITY;
        for (int i=0;i<pts.length;i++) for (int j=i+1;j<pts.length;j++){
            double dx=pts[i].x-pts[j].x, dy=pts[i].y-pts[j].y;
            best = Math.min(best, Math.hypot(dx,dy));
        }
        assertEquals(best, fast, 1e-9);
    }
}
