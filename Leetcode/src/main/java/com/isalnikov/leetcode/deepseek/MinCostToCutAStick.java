/**
 * LeetCode 1547 — Minimum Cost to Cut a Stick (Hard).
 * https://leetcode.com/problems/minimum-cost-to-cut-a-stick/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 16, 22 + 6000 случайных тестов против перебора перестановок.
 *
 * ЧТО: палка [0,n]; выполнить все разрезы в любом порядке; стоимость разреза =
 * длина текущего куска; минимум суммы.
 *
 * ПОЧЕМУ: границы 0,n + сортировка; dp[i][j] = (arr[j]-arr[i]) +
 * min_k(dp[i][k]+dp[k][j]); база j-i<=1 → 0; O(m^3), m<=102.
 *
 * МИНИ-ПРИМЕР: n=7, cuts=[1,3,4,5] → 16 (3,1,5,4: 7+3+4+2=16);
 * n=9, cuts=[5,6,1,4,2] → 22.
 * Сложность: O(m^3) время, O(m^2) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MinCostToCutAStick {

    /**
     * Интервальное DP по отсортированным границам.
     */
    public int minCost(int n, int[] cuts) {
        int c = cuts.length;
        int[] arr = new int[c + 2];
        System.arraycopy(cuts, 0, arr, 1, c);
        arr[0] = 0;
        arr[c + 1] = n;
        Arrays.sort(arr);

        int m = arr.length;
        int[][] dp = new int[m][m];

        for (int len = 2; len < m; len++) {
            for (int i = 0; i + len < m; i++) {
                int j = i + len;
                int best = Integer.MAX_VALUE;
                for (int k = i + 1; k < j; k++) {
                    int cur = dp[i][k] + dp[k][j];
                    if (cur < best) {
                        best = cur;
                    }
                }
                dp[i][j] = best + (arr[j] - arr[i]);
            }
        }
        return dp[0][m - 1];
    }
}
