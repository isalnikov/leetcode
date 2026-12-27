/**
 * LeetCode 1444 — Number of Ways of Cutting a Pizza (Hard).
 * https://leetcode.com/problems/number-of-ways-of-cutting-a-pizza/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 1, 1 + 10 000 случайных пицц rows,cols<=4 против brute-force.
 *
 * ЧТО: пицца rows,cols<=50 'A'/'.', k-1 разрезов; отдаём верх/лево; каждый
 * кусок >=1 яблоко; число способов mod 1e9+7; k<=10.
 *
 * ПОЧЕМУ: остаётся суффиксный прямоугольник [r..rows-1]x[c..cols-1];
 * solve(r,c,pieces) с префиксными суммами яблок; разрез по горизонтали/
 * вертикали допустим, если отдаваемая полоса содержит яблоко; мемоизация;
 * O(rows*cols*k*(rows+cols)).
 *
 * МИНИ-ПРИМЕР: ["A..","AAA","..."], k=3 → 3; ["A..","AA.","..."], k=3 → 1;
 * ["A..","A..","..."], k=1 → 1.
 * Сложность: O(rows*cols*k*(rows+cols)) время, O(rows*cols*k) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class NumberOfWaysOfCuttingAPizza {

    private static final int MOD = 1_000_000_007;
    private int rows, cols;
    private int[][] pref;
    private int[][][] memo;

    /**
     * Мемоизированный DP по суффиксным прямоугольникам.
     */
    public int ways(String[] pizza, int k) {
        rows = pizza.length;
        cols = pizza[0].length();

        pref = new int[rows + 1][cols + 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int apple = pizza[i].charAt(j) == 'A' ? 1 : 0;
                pref[i + 1][j + 1] = pref[i][j + 1] + pref[i + 1][j]
                        - pref[i][j] + apple;
            }
        }

        memo = new int[rows][cols][k + 1];
        for (int[][] plane : memo) {
            for (int[] row : plane) {
                Arrays.fill(row, -1);
            }
        }

        return solve(0, 0, k);
    }

    private int solve(int r, int c, int pieces) {
        if (pieces == 1) {
            return apples(r, c, rows, cols) > 0 ? 1 : 0;
        }
        if (memo[r][c][pieces] != -1) {
            return memo[r][c][pieces];
        }

        long ans = 0;

        for (int nr = r + 1; nr < rows; nr++) {
            if (apples(r, c, nr, cols) > 0) {
                ans += solve(nr, c, pieces - 1);
                if (ans >= MOD) {
                    ans -= MOD;
                }
            }
        }

        for (int nc = c + 1; nc < cols; nc++) {
            if (apples(r, c, rows, nc) > 0) {
                ans += solve(r, nc, pieces - 1);
                if (ans >= MOD) {
                    ans -= MOD;
                }
            }
        }

        memo[r][c][pieces] = (int) ans;
        return memo[r][c][pieces];
    }

    private int apples(int r1, int c1, int r2, int c2) {
        return pref[r2][c2] - pref[r1][c2] - pref[r2][c1] + pref[r1][c1];
    }
}
