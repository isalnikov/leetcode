/**
 * LeetCode 1463 — Cherry Pickup II (Hard).
 * https://leetcode.com/problems/cherry-pickup-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример 24 + 8000 случайных сеток rows,cols<=4 против полного перебора.
 *
 * ЧТО: сетка rows,cols<=70, вишни >=0; два робота (0,0) и (0,cols-1) идут
 * синхронно вниз со сдвигом столбца -1/0/+1; собирают вишни один раз;
 * максимум суммы.
 *
 * ПОЧЕМУ: dp[c1][c2] — лучший сбор после текущей строки; переход из 9 пар
 * предыдущих столбцов; add = grid[r][c1] + (c1==c2?0:grid[r][c2]);
 * O(rows*cols^2*9), память O(cols^2).
 *
 * МИНИ-ПРИМЕР: [[3,1,1],[2,5,1],[1,5,5],[2,1,1]] → 24 (A: 3,2,5,2;
 * B: 1,5,5,1).
 * Сложность: O(rows*cols^2) время, O(cols^2) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class CherryPickupII {

    /**
     * Синхронный DP по строкам для позиций двух роботов.
     */
    public int cherryPickup(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        final int NEG = -1;

        int[][] dp = new int[cols][cols];
        for (int[] row : dp) {
            Arrays.fill(row, NEG);
        }
        dp[0][cols - 1] = grid[0][0] + (cols == 1 ? 0 : grid[0][cols - 1]);

        for (int r = 1; r < rows; r++) {
            int[][] ndp = new int[cols][cols];
            for (int[] row : ndp) {
                Arrays.fill(row, NEG);
            }

            for (int c1 = 0; c1 < cols; c1++) {
                for (int c2 = 0; c2 < cols; c2++) {
                    int best = NEG;
                    for (int p1 = c1 - 1; p1 <= c1 + 1; p1++) {
                        if (p1 < 0 || p1 >= cols) {
                            continue;
                        }
                        for (int p2 = c2 - 1; p2 <= c2 + 1; p2++) {
                            if (p2 < 0 || p2 >= cols) {
                                continue;
                            }
                            best = Math.max(best, dp[p1][p2]);
                        }
                    }

                    if (best != NEG) {
                        int add = grid[r][c1] + (c1 == c2 ? 0 : grid[r][c2]);
                        ndp[c1][c2] = best + add;
                    }
                }
            }
            dp = ndp;
        }

        int answer = NEG;
        for (int c1 = 0; c1 < cols; c1++) {
            for (int c2 = 0; c2 < cols; c2++) {
                answer = Math.max(answer, dp[c1][c2]);
            }
        }
        return answer;
    }
}
