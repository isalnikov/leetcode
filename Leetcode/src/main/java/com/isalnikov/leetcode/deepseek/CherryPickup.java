/**
 * LeetCode 741 — Cherry Pickup (Hard).
 * https://leetcode.com/problems/cherry-pickup/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * exhaustive все сетки n<=3 (19767) + 5000 random n<=4 vs brute-force путей.
 *
 * ЧТО: n x n grid (0/1/-1): два прохода (0,0)→(n-1,n-1) и обратно;
 * вишня считается один раз; max или 0 если недостижимо.
 *
 * ПОЧЕМУ: обратный путь = второй прямой → два одновременных пути;
 * на шаге k оба на диагонали x+y=k; состояние (x,y); общая клетка — один раз;
 * 4 перехода. O(n^3) время, O(n^2) память.
 *
 * МИНИ-ПРИМЕР [[0,1,-1],[1,0,-1],[1,1,1]] → 5 (путь A: 3 + путь B: +2).
 */
package com.isalnikov.leetcode.deepseek;

public class CherryPickup {

    /**
     * Задача: максимум вишен при двух проходах (туда-обратно).
     */
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] == -1) return 0;
        final int NEG = Integer.MIN_VALUE / 4;
        int[][] dp = new int[n][n];
        for (int[] row : dp) java.util.Arrays.fill(row, NEG);
        dp[0][0] = grid[0][0];

        for (int k = 1; k <= 2 * n - 2; k++) {
            int[][] next = new int[n][n];
            for (int[] row : next) java.util.Arrays.fill(row, NEG);
            int lo = Math.max(0, k - (n - 1));
            int hi = Math.min(n - 1, k);
            for (int x = lo; x <= hi; x++) {
                int c1 = k - x;
                if (grid[x][c1] == -1) continue;
                for (int y = lo; y <= hi; y++) {
                    int c2 = k - y;
                    if (grid[y][c2] == -1) continue;
                    int best = NEG;
                    if (dp[x][y] > best) best = dp[x][y];
                    if (x > 0 && dp[x - 1][y] > best) best = dp[x - 1][y];
                    if (y > 0 && dp[x][y - 1] > best) best = dp[x][y - 1];
                    if (x > 0 && y > 0 && dp[x - 1][y - 1] > best) best = dp[x - 1][y - 1];
                    if (best == NEG) continue;
                    int gain = (x == y) ? grid[x][c1] : grid[x][c1] + grid[y][c2];
                    next[x][y] = best + gain;
                }
            }
            dp = next;
        }
        return Math.max(0, dp[n - 1][n - 1]);
    }
}
