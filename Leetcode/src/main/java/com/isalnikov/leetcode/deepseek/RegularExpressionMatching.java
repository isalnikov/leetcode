/**
 * LeetCode 10 — Regular Expression Matching (Hard).
 * https://leetcode.com/problems/regular-expression-matching/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны — канонический DP).
 */
package com.isalnikov.leetcode.deepseek;

public class RegularExpressionMatching {

    /**
     * Задача: сопоставить строку s с паттерном p; '.' — любой одиночный символ,
     * '*' — ноль или более повторов предыдущего элемента; совпадение должно
     * покрывать всю строку.
     *
     * Идея (bottom-up DP): dp[i][j] — совпадают ли первые i символов s и первые
     * j символов p. Для '*' (относится к p[j-2]): либо ноль повторов (dp[i][j-2]),
     * либо «съесть» s[i-1], если p[j-2] совпал (dp[i-1][j]). Иначе обычный переход
     * dp[i-1][j-1] при совпадении символа.
     *
     * Время O(m*n), память O(m*n).
     */
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        // Пустая строка: подходят только паттерн-хвосты вида "x*".
        for (int j = 1; j <= n; j++) if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    char prev = p.charAt(j - 2);
                    dp[i][j] = dp[i][j - 2];                       // ноль повторов
                    if (prev == '.' || prev == s.charAt(i - 1))    // один и более
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                } else {
                    dp[i][j] = (pc == '.' || pc == s.charAt(i - 1)) && dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }
}
