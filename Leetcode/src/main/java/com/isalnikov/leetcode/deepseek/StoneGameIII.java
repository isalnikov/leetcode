/**
 * LeetCode 1406 — Stone Game III (Hard).
 * https://leetcode.com/problems/stone-game-iii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры Bob, Alice, Tie + 6000 случайных тестов n<=12 против минимакса.
 *
 * ЧТО: брать 1..3 камня с начала; значения могут быть отрицательными;
 * оптимальная игра; вернуть Alice/Bob/Tie.
 *
 * ПОЧЕМУ: zero-sum; dp[i] — максимальная разница (текущий минус соперник)
 * на суффиксе i..n-1; dp[n]=0; dp[i]=max_{k=1..3}(sum(i..i+k-1)-dp[i+k]);
 * знак dp[0] определяет победителя; O(n).
 *
 * МИНИ-ПРИМЕР: [1,2,3,7]: dp=[-1,12,10,7,0] → Bob;
 * [1,2,3,-9]: dp=[15,14,12,-9,0] → Alice; [1,2,3,6] → Tie.
 * Сложность: O(n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

public class StoneGameIII {

    /**
     * DP по суффиксам: dp[i] = максимальная разность очков.
     */
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;
        long[] dp = new long[n + 1];
        dp[n] = 0;
        long negInf = -(1L << 60);

        for (int i = n - 1; i >= 0; i--) {
            long sum = 0;
            long best = negInf;
            for (int k = 1; k <= 3 && i + k <= n; k++) {
                sum += stoneValue[i + k - 1];
                best = Math.max(best, sum - dp[i + k]);
            }
            dp[i] = best;
        }

        if (dp[0] > 0) {
            return "Alice";
        } else if (dp[0] < 0) {
            return "Bob";
        } else {
            return "Tie";
        }
    }
}
