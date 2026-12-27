/**
 * LeetCode 1515 — Best Position for a Service Centre (Hard).
 * https://leetcode.com/problems/best-position-for-a-service-centre/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4.0, 2.828427 + 3000 случайных тестов против Вейцфельда (max diff 2.4e-9).
 *
 * ЧТО: n<=100 точек (0..100); точка минимизации суммы евклидовых расстояний.
 *
 * ПОЧЕМУ: функция выпукла; оптимум в bounding box; вложенный тернарный поиск
 * (внутри по y, снаружи по x); 100 итераций каждого; O(100^2*n).
 *
 * МИНИ-ПРИМЕР: [[0,1],[1,0],[1,2],[2,1]] → 4.0 (центр (1,1));
 * [[1,1],[3,3]] → sqrt(8) = 2.828427.
 * Сложность: O(100^2*n) время, O(1) доп. память.
 */
package com.isalnikov.leetcode.deepseek;

public class BestPositionForAServiceCentre {

    /**
     * Вложенный тернарный поиск по bounding box.
     */
    public double getMinDistSum(int[][] positions) {
        double minX = positions[0][0], maxX = positions[0][0];
        double minY = positions[0][1], maxY = positions[0][1];

        for (int[] p : positions) {
            minX = Math.min(minX, p[0]);
            maxX = Math.max(maxX, p[0]);
            minY = Math.min(minY, p[1]);
            maxY = Math.max(maxY, p[1]);
        }

        for (int iter = 0; iter < 100; iter++) {
            double m1x = minX + (maxX - minX) / 3.0;
            double m2x = maxX - (maxX - minX) / 3.0;
            double f1 = bestForX(m1x, positions, minY, maxY);
            double f2 = bestForX(m2x, positions, minY, maxY);
            if (f1 <= f2) {
                maxX = m2x;
            } else {
                minX = m1x;
            }
        }

        double bestX = (minX + maxX) / 2.0;
        return bestForX(bestX, positions, minY, maxY);
    }

    private double bestForX(double x, int[][] positions, double minY, double maxY) {
        double lo = minY;
        double hi = maxY;

        for (int iter = 0; iter < 100; iter++) {
            double m1y = lo + (hi - lo) / 3.0;
            double m2y = hi - (hi - lo) / 3.0;
            if (distSum(x, m1y, positions) <= distSum(x, m2y, positions)) {
                hi = m2y;
            } else {
                lo = m1y;
            }
        }

        return distSum(x, (lo + hi) / 2.0, positions);
    }

    private double distSum(double x, double y, int[][] positions) {
        double sum = 0.0;
        for (int[] p : positions) {
            sum += Math.hypot(x - p[0], y - p[1]);
        }
        return sum;
    }
}
