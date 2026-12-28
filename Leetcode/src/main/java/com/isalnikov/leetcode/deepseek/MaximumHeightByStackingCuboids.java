/**
 * LeetCode 1691 — Maximum Height by Stacking Cuboids (Hard).
 * https://leetcode.com/problems/maximum-height-by-stacking-cuboids/
 * Accepted (Java). Arbiter: выбран A (qwen4) — пришёл первым;
 * примеры 190, 76, 102 + 7000 случайных тестов n<=5 против брутфорса.
 *
 * ЧТО: n<=100 параллелепипедов; можно вращать; i ставится на j, если все три
 * измерения i <= j; максимум суммы высот стопки.
 *
 * ПОЧЕМУ: сортируем измерения каждого по возрастанию a<=b<=c; сортируем список
 * лексикографически; dp[i] = c_i + max(dp[j]) по j<i с dims_j <= dims_i;
 * ответ max dp; O(n^2).
 *
 * МИНИ-ПРИМЕР: [[50,45,20],[95,37,53],[45,23,12]] → 190;
 * [[38,25,45],[76,35,3]] → 76; [7,11,17]×6 → 102.
 * Сложность: O(n^2) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MaximumHeightByStackingCuboids {

    public int maxHeight(int[][] cuboids) {
        int n = cuboids.length;
        int[][] c = new int[n][3];
        for (int i = 0; i < n; i++) {
            int[] d = cuboids[i].clone();
            Arrays.sort(d);
            c[i] = d;
        }
        Arrays.sort(c, (x, y) -> {
            if (x[0] != y[0]) return x[0] - y[0];
            if (x[1] != y[1]) return x[1] - y[1];
            return x[2] - y[2];
        });
        int[] dp = new int[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            dp[i] = c[i][2];
            for (int j = 0; j < i; j++) {
                if (c[j][0] <= c[i][0] && c[j][1] <= c[i][1] && c[j][2] <= c[i][2]) {
                    dp[i] = Math.max(dp[i], c[i][2] + dp[j]);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}
