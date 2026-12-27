/**
 * LeetCode 214 — Shortest Palindrome (Hard).
 * https://leetcode.com/problems/shortest-palindrome/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ShortestPalindrome {

    /**
     * Задача: кратчайший палиндром допиской символов в НАЧАЛО.
     *
     * Инсайт (KMP): t = s + '#' + reverse(s); pi[m-1] = длина самого длинного
     * палиндромного префикса; ответ = reverse(s[p..n)) + s.
     *
     * Время O(n), память O(n).
     */
    public String shortestPalindrome(String s) {
        int n = s.length();
        String rev = new StringBuilder(s).reverse().toString();
        String t = s + "#" + rev;
        int m = t.length();
        int[] pi = new int[m];
        for (int i = 1; i < m; i++) {
            int j = pi[i - 1];
            while (j > 0 && t.charAt(i) != t.charAt(j)) j = pi[j - 1];
            if (t.charAt(i) == t.charAt(j)) j++;
            pi[i] = j;
        }
        int p = pi[m - 1];
        return new StringBuilder(s.substring(p)).reverse().append(s).toString();
    }
}
