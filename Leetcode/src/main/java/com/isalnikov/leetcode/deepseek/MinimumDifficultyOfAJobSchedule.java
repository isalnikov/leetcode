/**
 * LeetCode 1335 — Minimum Difficulty of a Job Schedule (Hard).
 * https://leetcode.com/problems/minimum-difficulty-of-a-job-schedule/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 7, -1, 3 + 5000 случайных тестов n<=8, d<=5 против перебора разрезов.
 *
 * ЧТО: массив n<=300 разбить на d непустых непрерывных дней; стоимость дня =
 * максимум на отрезке; минимизировать сумму; n<d → -1.
 *
 * ПОЧЕМУ: DP dp[k][i] — минимум для первых i работ за k дней; последний день
 * j..i-1 со стоимостью max; dp[k][i] = min_{j=k-1..i-1}(dp[k-1][j]+max);
 * скользящий максимум при движении j справа налево; O(d*n^2).
 *
 * МИНИ-ПРИМЕР: [6,5,4,3,2,1], d=2 → 7 (j=5: 6+1=7); [9,9,9], d=4 → -1;
 * [1,1,1], d=3 → 3.
 * Сложность: O(d*n^2) время, O(d*n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MinimumDifficultyOfAJobSchedule {

    /**
     * DP по дням и числу выполненных работ.
     */
    public int minDifficulty(int[] jobDifficulty, int d) {
        int n = jobDifficulty.length;
        if (n < d) return -1;

        int INF = Integer.MAX_VALUE / 2;
        int[][] dp = new int[d + 1][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, INF);
        }
        dp[0][0] = 0;

        for (int k = 1; k <= d; k++) {
            for (int i = k; i <= n; i++) {
                int maxDiff = 0;
                for (int j = i - 1; j >= k - 1; j--) {
                    maxDiff = Math.max(maxDiff, jobDifficulty[j]);
                    dp[k][i] = Math.min(dp[k][i], dp[k - 1][j] + maxDiff);
                }
            }
        }

        return dp[d][n];
    }
}
