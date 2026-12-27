/**
 * LeetCode 871 — Minimum Number of Refueling Stops (Hard).
 * https://leetcode.com/problems/minimum-number-of-refueling-stops/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 0, -1, 2 + 20 000 тестов n<=15 против перебора подмножеств.
 *
 * ЧТО: старт 0, топливо startFuel, цель target, станции [pos,fuel] по
 * возрастанию; заправка только если доехал; минимум заправок или -1.
 *
 * ПОЧЕМУ: DP по числу заправок: dp[t] = максимальная достижимая позиция
 * с t заправками; dp[0]=startFuel; для станции [pos,fuel] при dp[t]>=pos
 * обновляем dp[t+1]=max(dp[t+1], dp[t]+fuel); t сверху вниз (как 0/1
 * рюкзак) — станция не используется дважды; long (суммы до 5e11).
 *
 * МИНИ-ПРИМЕР: target=100, startFuel=10, stations=[[10,60],[20,30],
 *   [30,30],[60,40]]: dp после всех: [10,70,110,140,170]; min t с
 *   dp[t]>=100 → t=2.
 * Сложность: O(n^2) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumNumberOfRefuelingStops {

    /**
     * DP по числу заправок (0/1 рюкзак).
     */
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        int n = stations.length;
        long[] dp = new long[n + 1];
        dp[0] = startFuel;

        for (int i = 0; i < n; i++) {
            long pos = stations[i][0];
            long fuel = stations[i][1];
            for (int t = i; t >= 0; t--) {
                if (dp[t] >= pos) {
                    dp[t + 1] = Math.max(dp[t + 1], dp[t] + fuel);
                }
            }
        }

        for (int t = 0; t <= n; t++) {
            if (dp[t] >= target) {
                return t;
            }
        }
        return -1;
    }
}
