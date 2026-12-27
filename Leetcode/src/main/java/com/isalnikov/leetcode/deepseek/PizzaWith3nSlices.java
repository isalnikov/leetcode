/**
 * LeetCode 1388 — Pizza With 3n Slices (Hard).
 * https://leetcode.com/problems/pizza-with-3n-slices/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 10, 16 + 6000 случайных тестов m<=12 против перебора подмножеств.
 *
 * ЧТО: круглая пицца 3k кусков; выбор кусков = k попарно несоседних по кругу
 * элементов; максимум суммы.
 *
 * ПОЧЕМУ: 0 и m-1 соседние → любой набор в [0..m-2] или [1..m-1]; линейный DP
 * dp[i][j] = max(dp[i-1][j], dp[i-2][j-1]+value); ответ max двух отрезков.
 * O(m*k).
 *
 * МИНИ-ПРИМЕР: [1,2,3,4,5,6] → 10 (4+6); [8,9,8,6,1,1] → 16 (8+8).
 * Сложность: O(m*k) время, O(m*k) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class PizzaWith3nSlices {

    private static final int NEG = Integer.MIN_VALUE / 4;

    /**
     * Разбиение круга на два линейных случая и линейный DP.
     */
    public int maxSizeSlices(int[] slices) {
        int m = slices.length;
        int k = m / 3;

        return Math.max(linear(slices, 0, m - 2, k),
                        linear(slices, 1, m - 1, k));
    }

    private int linear(int[] a, int l, int r, int k) {
        int len = r - l + 1;
        int[][] dp = new int[len + 1][k + 1];
        for (int i = 0; i <= len; i++) {
            Arrays.fill(dp[i], NEG);
        }
        dp[0][0] = 0;

        for (int i = 1; i <= len; i++) {
            dp[i][0] = 0;
            int value = a[l + i - 1];
            int maxJ = Math.min(k, (i + 1) / 2);
            for (int j = 1; j <= maxJ; j++) {
                int best = dp[i - 1][j];
                if (i == 1) {
                    if (j == 1) {
                        best = Math.max(best, value);
                    }
                } else if (dp[i - 2][j - 1] != NEG) {
                    best = Math.max(best, dp[i - 2][j - 1] + value);
                }
                dp[i][j] = best;
            }
        }
        return dp[len][k];
    }
}
