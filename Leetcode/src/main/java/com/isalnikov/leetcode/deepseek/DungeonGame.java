/**
 * LeetCode 174 — Dungeon Game (Hard).
 * https://leetcode.com/problems/dungeon-game/
 * Accepted (Java). Арбитр: алгоритм local-deepseek (корректная база угла) + long для безопасности.
 */
package com.isalnikov.leetcode.deepseek;

public class DungeonGame {

    /**
     * Задача: минимальное начальное HP, чтобы дойти до принцессы (HP >= 1 всегда).
     *
     * Инсайт (обратный DP справа-снизу): dp[i][j] = HP на входе в клетку;
     * база dp[m-1][n-1] = max(1, 1-dungeon); переход через min(right, down).
     *
     * Время O(m*n), память O(m*n).
     */
    public int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length, n = dungeon[0].length;
        long[][] dp = new long[m][n];
        dp[m - 1][n - 1] = Math.max(1, 1L - dungeon[m - 1][n - 1]);
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (i == m - 1 && j == n - 1) continue;
                long need;
                if (i == m - 1) need = dp[i][j + 1];
                else if (j == n - 1) need = dp[i + 1][j];
                else need = Math.min(dp[i + 1][j], dp[i][j + 1]);
                dp[i][j] = Math.max(1, need - dungeon[i][j]);
            }
        }
        return (int) dp[0][0];
    }
}
