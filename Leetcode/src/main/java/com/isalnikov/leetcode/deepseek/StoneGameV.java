/**
 * LeetCode 1563 — Stone Game V (Hard).
 * https://leetcode.com/problems/stone-game-v/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 18, 28, 0 + 6000 случайных тестов против наивной рекурсии, n=500 ~8-23 мс.
 *
 * ЧТО: делим отрезок; Боб выбрасывает большую часть, Алиса получает меньшую
 * (при равенстве выбирает); до одного камня; максимум счёта.
 *
 * ПОЧЕМУ: dp(l,r) по отрезку; разрез k: left<right → left+dp(l,k);
 * left>right → right+dp(k+1,r); равно → max; префиксные суммы; O(n^3).
 *
 * МИНИ-ПРИМЕР: [6,2,3,4,5,5] → 18 (11+5+2); [7,7,7,7,7,7,7] → 28; [4] → 0.
 * Сложность: O(n^3) время, O(n^2) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class StoneGameV {

    private long[][] memo;
    private long[] pref;

    /**
     * Интервальное ДП с мемоизацией по разрезу.
     */
    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        pref = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pref[i + 1] = pref[i] + stoneValue[i];
        }
        memo = new long[n][n];
        for (long[] row : memo) {
            Arrays.fill(row, -1L);
        }
        return (int) dfs(0, n - 1);
    }

    private long dfs(int l, int r) {
        if (l == r) {
            return 0L;
        }
        if (memo[l][r] != -1L) {
            return memo[l][r];
        }
        long best = 0L;
        for (int k = l; k < r; k++) {
            long left = pref[k + 1] - pref[l];
            long right = pref[r + 1] - pref[k + 1];
            if (left < right) {
                best = Math.max(best, left + dfs(l, k));
            } else if (left > right) {
                best = Math.max(best, right + dfs(k + 1, r));
            } else {
                best = Math.max(best, left + dfs(l, k));
                best = Math.max(best, right + dfs(k + 1, r));
            }
        }
        memo[l][r] = best;
        return best;
    }
}
