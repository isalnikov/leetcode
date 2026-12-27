/**
 * LeetCode 63 — Unique Paths II (Medium).
 * https://leetcode.com/problems/unique-paths-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class UniquePathsII {

    /**
     * Задача: число уникальных путей в сетке с препятствиями (1 = стена).
     *
     * Инсайт (1D ДП): dp[j] — путей до столбца j; если клетка-стена → dp[j] = 0,
     * иначе dp[j] += dp[j-1] (сверху + слева). Затравка dp[0] = 1.
     *
     * Время O(m*n), память O(n).
     */
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid[0].length;
        int[] dp = new int[n];
        dp[0] = 1;
        for (int[] row : obstacleGrid) {
            for (int j = 0; j < n; j++) {
                if (row[j] == 1) dp[j] = 0;
                else if (j > 0) dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }
}
