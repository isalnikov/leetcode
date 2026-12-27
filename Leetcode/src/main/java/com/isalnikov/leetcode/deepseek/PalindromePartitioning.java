/**
 * LeetCode 131 — Palindrome Partitioning (Medium).
 * https://leetcode.com/problems/palindrome-partitioning/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class PalindromePartitioning {

    /**
     * Задача: разбить строку так, чтобы каждая часть была палиндромом; вернуть все разбиения.
     *
     * Инсайт: таблица палиндромов isPal[i][j] за O(n^2) + бэктрекинг по палиндромным префиксам.
     *
     * Время O(n^2 · 2^n), память O(n^2).
     */
    public List<List<String>> partition(String s) {
        int n = s.length();
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--)
            for (int j = i; j < n; j++)
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || isPal[i + 1][j - 1])) isPal[i][j] = true;
        List<List<String>> res = new ArrayList<>();
        backtrack(s, 0, isPal, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(String s, int start, boolean[][] isPal, List<String> path, List<List<String>> res) {
        if (start == s.length()) { res.add(new ArrayList<>(path)); return; }
        for (int i = start; i < s.length(); i++) {
            if (isPal[start][i]) {
                path.add(s.substring(start, i + 1));
                backtrack(s, i + 1, isPal, path, res);
                path.remove(path.size() - 1);
            }
        }
    }
}
