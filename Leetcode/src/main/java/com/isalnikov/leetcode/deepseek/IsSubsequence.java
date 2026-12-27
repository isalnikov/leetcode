/**
 * LeetCode 392 — Is Subsequence (Easy).
 * https://leetcode.com/problems/is-subsequence/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class IsSubsequence {

    /**
     * Задача: является ли s подпоследовательностью t.
     *
     * Инсайт: два указателя (жадный ранний обход t).
     *
     * Время O(|t|), память O(1).
     */
    public boolean isSubsequence(String s, String t) {
        int i = 0;
        for (int j = 0; j < t.length() && i < s.length(); j++) {
            if (t.charAt(j) == s.charAt(i)) {
                i++;
            }
        }
        return i == s.length();
    }
}
