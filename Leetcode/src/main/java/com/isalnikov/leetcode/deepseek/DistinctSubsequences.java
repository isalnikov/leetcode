/**
 * LeetCode 115 — Distinct Subsequences (Hard).
 * https://leetcode.com/problems/distinct-subsequences/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class DistinctSubsequences {

    /**
     * Задача: число различных подпоследовательностей s, равных t.
     *
     * Инсайт (1D ДП по t, справа налево): dp[j] — способов собрать t[0..j);
     * при s[i]==t[j-1] делаем dp[j] += dp[j-1]; dp[0]=1.
     *
     * Время O(n*m), память O(m).
     */
    public int numDistinct(String s, String t) {
        int n = s.length(), m = t.length();
        if (m > n) return 0;
        long[] dp = new long[m + 1];
        dp[0] = 1;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            for (int j = m; j >= 1; j--) if (c == t.charAt(j - 1)) dp[j] += dp[j - 1];
        }
        return (int) dp[m];
    }
}
