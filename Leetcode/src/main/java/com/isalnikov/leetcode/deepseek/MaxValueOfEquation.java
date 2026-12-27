/**
 * LeetCode 1499 — Max Value of Equation (Hard).
 * https://leetcode.com/problems/max-value-of-equation/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 3 + 12 000 случайных тестов n<=100 против O(n^2) брутфорса.
 *
 * ЧТО: точки отсортированы по x; максимум yi+yj+|xi-xj| при i<j, xj-xi<=k.
 *
 * ПОЧЕМУ: (yi-xi)+(yj+xj); для каждого j максимум (yi-xi) в окне xj-xi<=k;
 * монотонная дека с убывающими (yi-xi); O(n).
 *
 * МИНИ-ПРИМЕР: [[1,3],[2,0],[5,10],[6,-10]], k=1 → 4; [[0,0],[3,0],[9,2]],
 * k=3 → 3.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class MaxValueOfEquation {

    /**
     * Монотонная дека по значениям (y_i - x_i) в скользящем окне.
     */
    public int findMaxValueOfEquation(int[][] points, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        long ans = Long.MIN_VALUE;
        for (int j = 0; j < points.length; j++) {
            int x = points[j][0];
            int y = points[j][1];
            while (!dq.isEmpty() && x - points[dq.peekFirst()][0] > k) {
                dq.pollFirst();
            }
            if (!dq.isEmpty()) {
                int i = dq.peekFirst();
                ans = Math.max(ans, (long) y + x + ((long) points[i][1] - points[i][0]));
            }
            long cur = (long) y - x;
            while (!dq.isEmpty()
                    && ((long) points[dq.peekLast()][1] - points[dq.peekLast()][0]) <= cur) {
                dq.pollLast();
            }
            dq.offerLast(j);
        }
        return (int) ans;
    }
}
