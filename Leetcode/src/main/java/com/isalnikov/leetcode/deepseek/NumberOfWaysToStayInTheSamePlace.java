/**
 * LeetCode 1269 — Number of Ways to Stay in the Same Place After Some Steps (Hard).
 * https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 2, 8 + брутфорс-рекурсия steps<=10, arrLen<=6.
 *
 * ЧТО: указатель в 0 массива длины arrLen; шаг -1/0/+1 в пределах; число
 * способов вернуться в 0 ровно за steps шагов mod 1e9+7.
 *
 * ПОЧЕМУ: dp[pos] на шаг; ndp[pos]=dp[pos]+dp[pos-1]+dp[pos+1] mod;
 * обрезка limit=min(arrLen, steps+1) (дальше steps не уйти) → O(steps^2).
 *
 * МИНИ-ПРИМЕР: (3,3): [1,0,0]→[1,1,0]→[2,2,1]→[4,3,2] → 4;
 *   (2,4)→2; (4,2)→8.
 * Сложность: O(steps*min(arrLen,steps)) время, O(steps) память.
 */
package com.isalnikov.leetcode.deepseek;

public class NumberOfWaysToStayInTheSamePlace {

    /**
     * DP по шагам и позициям с обрезкой дальности.
     */
    public int numWays(int steps, int arrLen) {
        final int MOD = 1_000_000_007;
        int limit = Math.min(arrLen, steps + 1);
        int[] dp = new int[limit];
        dp[0] = 1;

        for (int step = 0; step < steps; step++) {
            int[] ndp = new int[limit];
            for (int pos = 0; pos < limit; pos++) {
                long ways = dp[pos];
                if (pos > 0) ways += dp[pos - 1];
                if (pos + 1 < limit) ways += dp[pos + 1];
                ndp[pos] = (int) (ways % MOD);
            }
            dp = ndp;
        }
        return dp[0];
    }
}
