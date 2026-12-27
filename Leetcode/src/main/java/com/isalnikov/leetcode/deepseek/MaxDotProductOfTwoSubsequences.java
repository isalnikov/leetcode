/**
 * LeetCode 1458 — Max Dot Product of Two Subsequences (Hard).
 * https://leetcode.com/problems/max-dot-product-of-two-subsequences/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 18, 21, -1 + 10 000 случайных тестов n,m<=6 против полного перебора.
 *
 * ЧТО: два массива n,m<=500 (±1000); максимум скалярного произведения
 * непустых подпоследовательностей одинаковой длины.
 *
 * ПОЧЕМУ: dp[i][j] — лучший dot product для префиксов; варианты: пропустить
 * nums1[i-1], пропустить nums2[j-1], взять пару prod, добавить prod к
 * dp[i-1][j-1]; база NEG (пустая запрещена); long; O(n*m).
 *
 * МИНИ-ПРИМЕР: [2,1,-2,5]/[3,0,-6] → 18 ([2,-2]·[3,-6] = 6+12);
 * [3,-2]/[2,-6,7] → 21 (3*7); [-1,-1]/[1,1] → -1.
 * Сложность: O(n*m) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MaxDotProductOfTwoSubsequences {

    /**
     * DP по префиксам двух массивов.
     */
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        final long NEG = Long.MIN_VALUE / 4;
        long[][] dp = new long[n + 1][m + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], NEG);
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                long prod = (long) nums1[i - 1] * nums2[j - 1];
                long best = Math.max(dp[i - 1][j], dp[i][j - 1]);
                best = Math.max(best, prod);
                if (dp[i - 1][j - 1] != NEG) {
                    best = Math.max(best, dp[i - 1][j - 1] + prod);
                }
                dp[i][j] = best;
            }
        }
        return (int) dp[n][m];
    }
}
