/**
 * LeetCode 1289 — Minimum Falling Path Sum II (Hard).
 * https://leetcode.com/problems/minimum-falling-path-sum-ii/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 13, 7 + 2000 случайных сеток n<=8 против O(n^3) DP, n=200 (-19800).
 *
 * ЧТО: n x n сетка; по одной клетке из каждой строки, соседние строки в разных
 * столбцах; минимизировать сумму; n<=200.
 *
 * ПОЧЕМУ: DP по строкам dp[c]; newdp[c]=grid[r][c]+min(dp[c'] c'!=c); два
 * минимума (min1/min2/minCol) дают O(n^2); при n==1 ответ grid[0][0].
 *
 * МИНИ-ПРИМЕР: [[1,2,3],[4,5,6],[7,8,9]]: [1,2,3]→[6,6,7]→[13,14,15] → 13.
 * Сложность: O(n^2) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumFallingPathSumII {

    /**
     * DP по строкам с двумя минимумами предыдущего слоя.
     */
    public int minFallingPathSum(int[][] grid) {
        int n = grid.length;
        if (n == 1) return grid[0][0];

        int[] dp = grid[0].clone();
        final int INF = Integer.MAX_VALUE / 4;

        for (int r = 1; r < n; r++) {
            int min1 = INF, min2 = INF, minCol = -1;
            for (int c = 0; c < n; c++) {
                if (dp[c] < min1) {
                    min2 = min1;
                    min1 = dp[c];
                    minCol = c;
                } else if (dp[c] < min2) {
                    min2 = dp[c];
                }
            }
            int[] dpNew = new int[n];
            for (int c = 0; c < n; c++) {
                int best = (c == minCol) ? min2 : min1;
                dpNew[c] = grid[r][c] + best;
            }
            dp = dpNew;
        }

        int ans = Integer.MAX_VALUE;
        for (int c = 0; c < n; c++) {
            ans = Math.min(ans, dp[c]);
        }
        return ans;
    }
}
