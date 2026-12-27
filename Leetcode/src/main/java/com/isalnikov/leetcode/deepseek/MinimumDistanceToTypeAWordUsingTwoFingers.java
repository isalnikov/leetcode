/**
 * LeetCode 1320 — Minimum Distance to Type a Word Using Two Fingers (Hard).
 * https://leetcode.com/problems/minimum-distance-to-type-a-word-using-two-fingers/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры CAKE=3, HAPPY=6 + 5000 случайных слов n<=12 против 2^(n-1) перебора.
 *
 * ЧТО: слово (n<=300); клавиатура 6 колонок; манхэттен; два пальца; первый
 * символ и первое использование каждого пальца бесплатны; минимум суммы.
 *
 * ПОЧЕМУ: DP dp[27][27]: позиции пальцев (0..25 буквы, 26=FREE); для буквы c:
 * палец a → (c,b) + (a==FREE?0:dist(a,c)); палец b → (a,c) + (b==FREE?0:dist(b,c));
 * ответ min по состояниям; O(n*27^2).
 *
 * МИНИ-ПРИМЕР: "CAKE" → 3: C пальцем1 (0), A пальцем1 (+2), K пальцем2 (0),
 * E пальцем2 K→E (+1). "HAPPY" → 6.
 * Сложность: O(n*27^2) время, O(27^2) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MinimumDistanceToTypeAWordUsingTwoFingers {

    /**
     * Двумерное ДП по позициям двух пальцев.
     */
    public int minimumDistance(String word) {
        final int FREE = 26;
        final int INF = Integer.MAX_VALUE / 4;
        int[][] dp = new int[27][27];
        for (int[] row : dp) Arrays.fill(row, INF);
        dp[FREE][FREE] = 0;

        for (int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'A';
            int[][] next = new int[27][27];
            for (int[] row : next) Arrays.fill(row, INF);

            for (int a = 0; a < 27; a++) {
                for (int b = 0; b < 27; b++) {
                    if (dp[a][b] == INF) continue;

                    int costA = (a == FREE) ? 0 : dist(a, c);
                    next[c][b] = Math.min(next[c][b], dp[a][b] + costA);

                    int costB = (b == FREE) ? 0 : dist(b, c);
                    next[a][c] = Math.min(next[a][c], dp[a][b] + costB);
                }
            }
            dp = next;
        }

        int ans = INF;
        for (int a = 0; a < 27; a++) {
            for (int b = 0; b < 27; b++) {
                ans = Math.min(ans, dp[a][b]);
            }
        }
        return ans;
    }

    private int dist(int x, int y) {
        return Math.abs(x / 6 - y / 6) + Math.abs(x % 6 - y % 6);
    }
}
