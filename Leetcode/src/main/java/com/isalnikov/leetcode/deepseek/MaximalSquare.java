/**
 * LeetCode 221 — Maximal Square (Medium).
 * https://leetcode.com/problems/maximal-square/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MaximalSquare {

    /**
     * Задача: площадь наибольшего квадрата из '1'.
     *
     * Инсайт (DP): dp[i][j] = min(dp[i-1][j], dp[i][j-1], dp[i-1][j-1]) + 1 для '1';
     * память сжата до одной строки.
     *
     * Время O(m*n), память O(n).
     */
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length;
        if (m == 0) return 0;
        int n = matrix[0].length;
        int[] dp = new int[n + 1];
        int maxSide = 0;
        for (int i = 1; i <= m; i++) {
            int prev = 0;
            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                if (matrix[i - 1][j - 1] == '1') {
                    dp[j] = Math.min(Math.min(dp[j], dp[j - 1]), prev) + 1;
                    if (dp[j] > maxSide) maxSide = dp[j];
                } else {
                    dp[j] = 0;
                }
                prev = temp;
            }
        }
        return maxSide * maxSide;
    }
}
