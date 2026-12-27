/**
 * LeetCode 1473 — Paint House III (Hard).
 * https://leetcode.com/problems/paint-house-iii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 9, 11 + 10 000 случайных тестов m<=5,n<=3 против полного перебора.
 *
 * ЧТО: m домов, n цветов; фиксированные дома не перекрашиваются; ровно target
 * кварталов; минимум стоимости или -1.
 *
 * ПОЧЕМУ: DP по домам dp[color][k]; переход cur: nk=k+(cur!=prev?1:0);
 * фиксированный дом — только свой цвет, add=0; иначе cost[i][cur-1];
 * ответ min dp[color][target] или -1; O(m*n^2*target).
 *
 * МИНИ-ПРИМЕР: [0,0,0,0,0], ... target=3 → 9 ([1,2,2,1,1]);
 * [0,2,1,2,0] → 11 ([2,2,1,2,2]).
 * Сложность: O(m*n^2*target) время, O(n*target) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class PaintHouseIII {

    /**
     * DP по домам: цвет последнего дома и число кварталов.
     */
    public int minCost(int[] houses, int[][] cost, int m, int n, int target) {
        final int INF = Integer.MAX_VALUE / 4;
        int[][] dp = new int[n + 1][target + 1];
        for (int[] row : dp) Arrays.fill(row, INF);

        if (houses[0] == 0) {
            for (int c = 1; c <= n; c++) {
                dp[c][1] = cost[0][c - 1];
            }
        } else {
            dp[houses[0]][1] = 0;
        }

        for (int i = 1; i < m; i++) {
            int[][] ndp = new int[n + 1][target + 1];
            for (int[] row : ndp) Arrays.fill(row, INF);

            for (int prev = 1; prev <= n; prev++) {
                for (int k = 1; k <= target; k++) {
                    if (dp[prev][k] == INF) continue;

                    for (int cur = 1; cur <= n; cur++) {
                        if (houses[i] != 0 && houses[i] != cur) continue;

                        int nk = k + (cur != prev ? 1 : 0);
                        if (nk > target) continue;

                        int add = (houses[i] == 0) ? cost[i][cur - 1] : 0;
                        ndp[cur][nk] = Math.min(ndp[cur][nk], dp[prev][k] + add);
                    }
                }
            }
            dp = ndp;
        }

        int ans = INF;
        for (int c = 1; c <= n; c++) {
            ans = Math.min(ans, dp[c][target]);
        }
        return ans == INF ? -1 : ans;
    }
}
