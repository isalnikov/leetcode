/**
 * LeetCode 1312 — Minimum Insertion Steps to Make a String Palindrome (Hard).
 * https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 0, 2, 5 + 3000 случайных строк n<=10 против брутфорса n-LPS.
 *
 * ЧТО: минимум вставок символов, чтобы строка s (n<=500) стала палиндромом.
 *
 * ПОЧЕМУ: интервальное ДП dp[i][j]: s[i]==s[j] → dp[i+1][j-1]; иначе
 * 1+min(dp[i+1][j], dp[i][j-1]); база len 1 → 0; ответ dp[0][n-1]; O(n^2).
 *
 * МИНИ-ПРИМЕР: "mbadm": len2 все 1; len3 все 2; len4 3; "mbadm": m==m →
 * dp["bad"]=2 → 2. "zzazz" → 0; "leetcode" → 5.
 * Сложность: O(n^2) время и память.
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumInsertionStepsToMakePalindrome {

    /**
     * Интервальное ДП по длине подстроки.
     */
    public int minInsertions(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }
}
