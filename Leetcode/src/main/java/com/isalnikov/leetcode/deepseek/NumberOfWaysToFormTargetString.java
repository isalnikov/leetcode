/**
 * LeetCode 1639 — Number of Ways to Form a Target String Given a Dictionary (Hard).
 * https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 6, 4 + 6000 случайных тестов против брутфорса.
 *
 * ЧТО: words одинаковой длины m, target; собираем target по строго возрастающим
 * столбцам; число способов mod 1e9+7.
 *
 * ПОЧЕМУ: cnt[col][c]; dp[j] — способы собрать префикс длины j; по столбцам
 * dp[j] += dp[j-1]*cnt[col][target[j-1]] (j вниз); t>m → 0; O(words*m+m*t).
 *
 * МИНИ-ПРИМЕР: ["acca","bbbb","caca"], "aba" → 6; ["abba","baab"], "bab" → 4.
 * Сложность: O(words*m + m*t) время, O(m*26 + t) память.
 */
package com.isalnikov.leetcode.deepseek;

public class NumberOfWaysToFormTargetString {

    public int numWays(String[] words, String target) {
        final int MOD = 1_000_000_007;
        int m = words[0].length();
        int t = target.length();
        if (t > m) return 0;

        int[][] cnt = new int[m][26];
        for (String w : words) {
            for (int col = 0; col < m; col++) {
                cnt[col][w.charAt(col) - 'a']++;
            }
        }

        long[] dp = new long[t + 1];
        dp[0] = 1;

        for (int col = 0; col < m; col++) {
            int maxJ = Math.min(t, col + 1);
            for (int j = maxJ; j >= 1; j--) {
                int ch = target.charAt(j - 1) - 'a';
                dp[j] = (dp[j] + dp[j - 1] * cnt[col][ch]) % MOD;
            }
        }

        return (int) dp[t];
    }
}
