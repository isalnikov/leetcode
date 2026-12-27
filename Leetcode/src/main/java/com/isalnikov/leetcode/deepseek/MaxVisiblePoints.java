/**
 * LeetCode 1610 — Maximum Number of Visible Points (Hard).
 * https://leetcode.com/problems/maximum-number-of-visible-points/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 5 + 12 000 случайных тестов n<=10 против brute-force по направлениям.
 *
 * ЧТО: точки на плоскости, позиция location, угол обзора angle; включительный
 * сектор; точки в location всегда видны; максимум видимых.
 *
 * ПОЧЕМУ: полярные углы atan2 в [0,360); same для location; сортировка + дубль
 * +360; окно ширины angle (EPS) длины <= m двумя указателями; O(n log n).
 *
 * МИНИ-ПРИМЕР: [[2,1],[2,2],[3,3]], 90, [1,1] → 3 (0°,45°,45°);
 * [[1,1],[2,2],[3,3],[4,4],[1,1]], 0, [1,1] → 5 (same=2 + 45°×3).
 * Сложность: O(n log n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MaxVisiblePoints {

    /**
     * Полярные углы, дублирование +360, скользящее окно.
     */
    public int visiblePoints(List<List<Integer>> points, int angle, List<Integer> location) {
        int same = 0;
        List<Double> angles = new ArrayList<>();
        int lx = location.get(0);
        int ly = location.get(1);

        for (List<Integer> p : points) {
            int dx = p.get(0) - lx;
            int dy = p.get(1) - ly;
            if (dx == 0 && dy == 0) {
                same++;
            } else {
                double deg = Math.toDegrees(Math.atan2(dy, dx));
                if (deg < 0) {
                    deg += 360.0;
                }
                angles.add(deg);
            }
        }

        int m = angles.size();
        if (m == 0) {
            return same;
        }

        Collections.sort(angles);

        double[] a = new double[2 * m];
        for (int i = 0; i < m; i++) {
            a[i] = angles.get(i);
            a[i + m] = angles.get(i) + 360.0;
        }

        final double EPS = 1e-9;
        int best = 0;
        int left = 0;
        for (int right = 0; right < 2 * m; right++) {
            while (left <= right
                    && (right - left + 1 > m || a[right] - a[left] > angle + EPS)) {
                left++;
            }
            best = Math.max(best, right - left + 1);
        }

        return same + best;
    }
}
