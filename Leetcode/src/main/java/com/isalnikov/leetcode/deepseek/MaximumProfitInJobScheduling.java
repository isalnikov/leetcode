/**
 * LeetCode 1235 — Maximum Profit in Job Scheduling (Hard).
 * https://leetcode.com/problems/maximum-profit-in-job-scheduling/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 120, 150, 6 + 3000 случайных тестов n<=15 против перебора подмножеств.
 *
 * ЧТО: n работ startTime/endTime/profit (n<=5e4); выбрать непересекающиеся
 * (end <= start следующей) с максимальной суммой прибыли.
 *
 * ПОЧЕМУ: weighted interval scheduling: сортируем по end; dp[i] — максимум для
 * первых i работ; dp[i] = max(dp[i-1], dp[p] + profit_i), p = число работ с
 * end <= start_i (upper_bound по ends). O(n log n).
 *
 * МИНИ-ПРИМЕР: [1,2,3,3]/[3,4,5,6]/[50,10,40,70]:
 * dp: 50, 50, 90, 120 → 120.
 * Сложность: O(n log n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MaximumProfitInJobScheduling {

    /**
     * Сортировка по end + DP с бинарным поиском предшественника.
     */
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] jobs = new int[n][3];
        for (int i = 0; i < n; i++) {
            jobs[i][0] = endTime[i];
            jobs[i][1] = startTime[i];
            jobs[i][2] = profit[i];
        }
        Arrays.sort(jobs, (a, b) -> Integer.compare(a[0], b[0]));

        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            ends[i] = jobs[i][0];
        }

        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int start = jobs[i - 1][1];
            int p = upperBound(ends, i - 1, start);
            dp[i] = Math.max(dp[i - 1], dp[p] + jobs[i - 1][2]);
        }
        return dp[n];
    }

    private int upperBound(int[] ends, int hi, int key) {
        int lo = 0;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (ends[mid] <= key) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
