/**
 * LeetCode 343 — Integer Break (Medium).
 * https://leetcode.com/problems/integer-break/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class IntegerBreak {

    /**
     * Задача: разложить n на >=2 слагаемых, максимизировать произведение.
     *
     * Инсайт (DP): dp[i] = max(dp[i], max(j,dp[j]) * max(i-j,dp[i-j])).
     *
     * Время O(n^2), память O(n).
     */
    public int integerBreak(int n) {
        int[] dp = new int[n + 1];
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                dp[i] = Math.max(dp[i], Math.max(j, dp[j]) * Math.max(i - j, dp[i - j]));
            }
        }
        return dp[n];
    }
}
