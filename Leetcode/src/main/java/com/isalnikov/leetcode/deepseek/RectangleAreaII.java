/**
 * LeetCode 850 — Rectangle Area II (Hard).
 * https://leetcode.com/problems/rectangle-area-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 6 и 49 + 2000 случайных тестов против растровой дискретизации.
 *
 * ЧТО: n<=200 прямоугольников [x1,y1,x2,y2]; площадь объединения мод 1e9+7.
 *
 * ПОЧЕМУ: уникальные x-координаты режут плоскость на вертикальные полосы;
 * внутри полосы состав активных прямоугольников постоянен, вклад = ширина *
 * длина объединения y-интервалов (сортировка + слияние). O(n^2 log n).
 *
 * МИНИ-ПРИМЕР: [[0,0,2,2],[1,0,2,3],[1,0,3,1]]: xs=[0,1,2,3];
 *   [0,1]: R1 → 1*2=2; [1,2]: R1,R2,R3 → union y [0,3] → 1*3=3;
 *   [2,3]: R3 → 1*1=1; итого 6.
 * Сложность: O(n^2 log n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RectangleAreaII {

    /**
     * Вертикальные полосы по уникальным x + слияние y-интервалов.
     */
    public int rectangleArea(int[][] rectangles) {
        final long MOD = 1_000_000_007L;

        int n = rectangles.length;
        int[] xs = new int[2 * n];
        int k = 0;
        for (int[] r : rectangles) {
            xs[k++] = r[0];
            xs[k++] = r[2];
        }
        Arrays.sort(xs);

        int m = 0;
        for (int i = 0; i < xs.length; i++) {
            if (i == 0 || xs[i] != xs[i - 1]) {
                xs[m++] = xs[i];
            }
        }

        long area = 0;

        for (int i = 0; i + 1 < m; i++) {
            int xL = xs[i];
            int xR = xs[i + 1];

            List<int[]> intervals = new ArrayList<>();
            for (int[] r : rectangles) {
                if (r[0] <= xL && xR <= r[2]) {
                    intervals.add(new int[]{r[1], r[3]});
                }
            }
            if (intervals.isEmpty()) {
                continue;
            }

            intervals.sort((a, b) -> {
                if (a[0] != b[0]) {
                    return Integer.compare(a[0], b[0]);
                }
                return Integer.compare(a[1], b[1]);
            });

            long unionLen = 0;
            int curL = intervals.get(0)[0];
            int curR = intervals.get(0)[1];

            for (int j = 1; j < intervals.size(); j++) {
                int[] seg = intervals.get(j);
                if (seg[0] > curR) {
                    unionLen += (long) curR - curL;
                    curL = seg[0];
                    curR = seg[1];
                } else {
                    curR = Math.max(curR, seg[1]);
                }
            }
            unionLen += (long) curR - curL;

            long width = (long) xR - xL;
            area = (area + (width % MOD) * (unionLen % MOD)) % MOD;
        }

        return (int) area;
    }
}
