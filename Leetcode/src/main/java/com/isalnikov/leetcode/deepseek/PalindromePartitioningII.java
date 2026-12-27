/**
 * LeetCode 132 — Palindrome Partitioning II (Hard).
 * https://leetcode.com/problems/palindrome-partitioning-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PalindromePartitioningII {

    /**
     * Задача: минимальное число разрезов строки на палиндромные подстроки.
     *
     * Инсайт: таблица палиндромов isPal[i][j] за O(n^2); DP cut[i] = min по палиндромным
     * суффиксам s[j..i] (либо 0 при j==0, иначе cut[j-1]+1).
     *
     * Время O(n^2), память O(n^2).
     */
    public int minCut(String s) {
        int n = s.length();
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--)
            for (int j = i; j < n; j++)
                isPal[i][j] = (s.charAt(i) == s.charAt(j)) && (j - i < 2 || isPal[i + 1][j - 1]);
        int[] cut = new int[n];
        for (int i = 0; i < n; i++) {
            cut[i] = i;
            for (int j = 0; j <= i; j++)
                if (isPal[j][i]) cut[i] = (j == 0) ? 0 : Math.min(cut[i], cut[j - 1] + 1);
        }
        return cut[n - 1];
    }
}
