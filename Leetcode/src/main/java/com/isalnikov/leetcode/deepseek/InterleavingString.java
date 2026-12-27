/**
 * LeetCode 97 — Interleaving String (Medium).
 * https://leetcode.com/problems/interleaving-string/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class InterleavingString {

    /**
     * Задача: является ли s3 чередованием s1 и s2.
     *
     * Инсайт (1D DP): dp[j] = собирается ли s3[0..i+j) из s1[0..i) и s2[0..j);
     * последний символ берём из s1 (сверху) или из s2 (слева). Сначала сверяем длины.
     *
     * Время O(n*m), память O(m).
     */
    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length(), m = s2.length();
        if (n + m != s3.length()) return false;
        boolean[] dp = new boolean[m + 1];
        dp[0] = true;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                if (i == 0 && j == 0) continue;
                int k = i + j - 1;
                boolean cur = false;
                if (i > 0 && s1.charAt(i - 1) == s3.charAt(k)) cur = dp[j];
                if (!cur && j > 0 && s2.charAt(j - 1) == s3.charAt(k)) cur = dp[j - 1];
                dp[j] = cur;
            }
        }
        return dp[m];
    }
}
