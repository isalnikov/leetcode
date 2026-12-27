/**
 * LeetCode 64 — Minimum Path Sum (Medium).
 * https://leetcode.com/problems/minimum-path-sum/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumPathSum {

    /**
     * Задача: минимальная сумма пути из левого верхнего угла в правый нижний
     * (только вправо/вниз).
     *
     * Инсайт (1D ДП): dp[j] = grid[i][j] + min(dp[j] сверху, dp[j-1] слева);
     * первая строка — только вправо, первый столбец — только вниз.
     *
     * Время O(m*n), память O(n).
     */
    public int minPathSum(int[][] grid) {
        int n = grid[0].length;
        int[] dp = new int[n];
        dp[0] = grid[0][0];
        for (int j = 1; j < n; j++) dp[j] = dp[j - 1] + grid[0][j];
        for (int i = 1; i < grid.length; i++) {
            dp[0] += grid[i][0];
            for (int j = 1; j < n; j++) dp[j] = grid[i][j] + Math.min(dp[j], dp[j - 1]);
        }
        return dp[n - 1];
    }
}
