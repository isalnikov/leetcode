/**
 * LeetCode 1449 — Form Largest Integer With Digits That Add up to Target (Hard).
 * https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * "7772", "85", "0" + 8000 случайных тестов против brute-force DFS.
 *
 * ЧТО: cost[0..8] — стоимости цифр 1..9; максимальное число из цифр 1..9
 * с суммарной стоимостью ровно target; если нельзя — "0".
 *
 * ПОЧЕМУ: длина важнее лексикографики; dp[t] — максимальная длина для
 * стоимости t; dp[0]=0; dp[t]=max(dp[t-cost[d-1]]+1); восстановление жадно
 * с 9 вниз при dp[rem-c]==dp[rem]-1; O(9*target).
 *
 * МИНИ-ПРИМЕР: [4,3,2,5,6,7,2,5,5], 9 → "7772"; [7,6,5,5,5,6,8,7,8], 12 →
 * "85"; [2,4,6,2,4,6,4,4,4], 5 → "0"; [2,4,6,8,10,12,14,16,18], 6 → "111".
 * Сложность: O(9*target) время, O(target) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class FormLargestIntegerWithDigits {

    /**
     * DP на максимальную длину + жадное восстановление ответа.
     */
    public String largestNumber(int[] cost, int target) {
        int[] dp = new int[target + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int t = 1; t <= target; t++) {
            for (int d = 1; d <= 9; d++) {
                int c = cost[d - 1];
                if (t >= c && dp[t - c] >= 0) {
                    dp[t] = Math.max(dp[t], dp[t - c] + 1);
                }
            }
        }
        if (dp[target] < 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        int rem = target;
        while (rem > 0) {
            for (int d = 9; d >= 1; d--) {
                int c = cost[d - 1];
                if (rem >= c && dp[rem - c] == dp[rem] - 1) {
                    sb.append(d);
                    rem -= c;
                    break;
                }
            }
        }
        return sb.toString();
    }
}
