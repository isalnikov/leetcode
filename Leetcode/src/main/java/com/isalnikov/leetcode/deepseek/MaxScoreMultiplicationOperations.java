/**
 * LeetCode 1537 — Maximum Score From Performing Multiplication Operations (Hard).
 * https://leetcode.com/problems/maximum-score-from-performing-multiplication-operations/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 14, 102, 21 + 10 000 случайных тестов n<=10 против перебора.
 *
 * ЧТО: nums n<=1e5, multipliers m<=1000; брать левый/правый край, умножать
 * на multipliers[i]; максимум суммы.
 *
 * ПОЧЕМУ: состояние — число взятых слева l после i операций; dp[l]; взяли
 * слева → next[l+1], справа → next[l]; max по l в конце; O(m^2), O(m).
 *
 * МИНИ-ПРИМЕР: [1,2,3], [3,2,1] → 14; [-5,-3,-3,-2,7,1], [-10,-5,3,4,6] → 102;
 * [1..6] ones → 21.
 * Сложность: O(m^2) время, O(m) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MaxScoreMultiplicationOperations {

    /**
     * DP по числу операций и числу взятых слева элементов.
     */
    public int maximumScore(int[] nums, int[] multipliers) {
        int n = nums.length;
        int m = multipliers.length;
        long NEG = Long.MIN_VALUE / 4;
        long[] dp = new long[m + 1];
        long[] next = new long[m + 1];
        Arrays.fill(dp, NEG);
        dp[0] = 0L;

        for (int i = 0; i < m; i++) {
            Arrays.fill(next, NEG);
            for (int l = 0; l <= i; l++) {
                if (dp[l] == NEG) continue;
                int r = i - l;

                next[l + 1] = Math.max(next[l + 1],
                        dp[l] + (long) nums[l] * multipliers[i]);

                int rightIdx = n - 1 - r;
                next[l] = Math.max(next[l],
                        dp[l] + (long) nums[rightIdx] * multipliers[i]);
            }
            long[] tmp = dp;
            dp = next;
            next = tmp;
        }

        long ans = NEG;
        for (int l = 0; l <= m; l++) {
            ans = Math.max(ans, dp[l]);
        }
        return (int) ans;
    }
}
