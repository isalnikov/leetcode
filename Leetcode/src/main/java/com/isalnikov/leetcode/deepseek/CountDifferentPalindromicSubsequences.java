/**
 * LeetCode 730 — Count Different Palindromic Subsequences (Hard).
 * https://leetcode.com/problems/count-different-palindromic-subsequences/
 * Accepted (Java). Arbiter: выбран A (qwen4) — первым завершил;
 * exhaustively все строки длины <=6 над {a,b,c} + 3000 random — 0 расхождений.
 * A заметил ошибку условия в ТЗ (по lo/j) и исправил на lo/hi.
 *
 * ЧТО: число различных непустых палиндромных подпоследовательностей (как строк),
 * mod 1e9+7.
 *
 * ПОЧЕМУ: интервальный DP dp[i][j]: s[i]!=s[j] → dp[i+1][j]+dp[i][j-1]-dp[i+1][j-1];
 * s[i]==s[j]: lo=next[i], hi=prev[j]: lo>hi → 2*inner+2; lo==hi → 2*inner+1;
 * lo<hi → 2*inner - dp[lo+1][hi-1].
 *
 * КАК: по возрастанию длины; next/prev за O(n). O(n^2) время и память.
 *
 * МИНИ-ПРИМЕР "bccb" → 6 (b,c,bb,cc,bcb,bccb); "aaaa" → 4; "abcd" → 4.
 */
package com.isalnikov.leetcode.deepseek;

public class CountDifferentPalindromicSubsequences {

    /**
     * Задача: число различных палиндромных подпоследовательностей (mod 1e9+7).
     */
    public int countPalindromicSubsequences(String s) {
        final int MOD = 1_000_000_007;
        int n = s.length();
        int[] next = new int[n];
        int[] prev = new int[n];
        for (int c = 'a'; c <= 'z'; c++) {
            int last = -1;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == c) {
                    if (last != -1) prev[i] = last;
                    last = i;
                }
            }
            last = n;
            for (int i = n - 1; i >= 0; i--) {
                if (s.charAt(i) == c) {
                    if (last != n) next[i] = last;
                    last = i;
                }
            }
        }
        long[][] dp = new long[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = 1;
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i][j] = (dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1] + MOD) % MOD;
                } else {
                    int lo = next[i];
                    int hi = prev[j];
                    if (lo > hi) {
                        dp[i][j] = (2 * dp[i + 1][j - 1] + 2) % MOD;
                    } else if (lo == hi) {
                        dp[i][j] = (2 * dp[i + 1][j - 1] + 1) % MOD;
                    } else {
                        dp[i][j] = (2 * dp[i + 1][j - 1] - dp[lo + 1][hi - 1] + MOD) % MOD;
                    }
                }
            }
        }
        return (int) dp[0][n - 1];
    }
}
