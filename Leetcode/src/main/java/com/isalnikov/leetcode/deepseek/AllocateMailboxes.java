/**
 * LeetCode 1478 — Allocate Mailboxes (Hard).
 * https://leetcode.com/problems/allocate-mailboxes/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 5, 9 + 6000 случайных тестов n<=8 против перебора подмножеств позиций.
 *
 * ЧТО: дома на прямой (n<=100), k ящиков; минимум суммы расстояний до ближайшего.
 *
 * ПОЧЕМУ: сортировка; непрерывные группы; медиана houses[(i+j)/2] даёт
 * cost[i][j]; dp[g][i] = min_j(dp[g-1][j]+cost[j][i-1]); dp[0][0]=0; dp[k][n];
 * O(n^3+k*n^2).
 *
 * МИНИ-ПРИМЕР: [1,4,8,10,20], k=3 → 5 ([1,4] cost3 + [8,10] cost2 + [20] 0);
 * [2,3,5,12,18], k=2 → 9 ([2,3,5] cost3 + [12,18] cost6).
 * Сложность: O(n^3 + k*n^2) время, O(n^2 + k*n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class AllocateMailboxes {

    /**
     * Сортировка + стоимость групп через медиану + DP по числу ящиков.
     */
    public int minDistance(int[] houses, int k) {
        Arrays.sort(houses);
        int n = houses.length;
        int[][] cost = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int mid = (i + j) / 2;
                int sum = 0;
                for (int t = i; t <= j; t++) {
                    sum += Math.abs(houses[t] - houses[mid]);
                }
                cost[i][j] = sum;
            }
        }
        int INF = 1_000_000_000;
        int[][] dp = new int[k + 1][n + 1];
        for (int g = 0; g <= k; g++) {
            Arrays.fill(dp[g], INF);
        }
        dp[0][0] = 0;
        for (int g = 1; g <= k; g++) {
            for (int i = g; i <= n; i++) {
                for (int j = g - 1; j < i; j++) {
                    if (dp[g - 1][j] != INF) {
                        dp[g][i] = Math.min(dp[g][i], dp[g - 1][j] + cost[j][i - 1]);
                    }
                }
            }
        }
        return dp[k][n];
    }
}
