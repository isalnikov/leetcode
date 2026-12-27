/**
 * LeetCode 62 — Unique Paths (Medium).
 * https://leetcode.com/problems/unique-paths/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class UniquePaths {

    /**
     * Задача: число уникальных путей из левого верхнего угла сетки m x n
     * в правый нижний (только вправо/вниз).
     *
     * Инсайт (ДП, сжатие до 1D): dp[j] — путей до столбца j текущей строки;
     * dp[j] += dp[j-1] одновременно учитывает ход сверху и слева. Граница = 1.
     *
     * Время O(m*n), память O(n).
     */
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }
}
