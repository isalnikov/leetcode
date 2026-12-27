/**
 * LeetCode 242 — Valid Anagram (Easy).
 * https://leetcode.com/problems/valid-anagram/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ValidAnagram {

    /**
     * Задача: является ли t анаграммой s.
     *
     * Инсайт (частотный массив int[26]): +1 для s, -1 для t; все нули → анаграмма.
     *
     * Время O(n), память O(1).
     */
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) if (c != 0) return false;
        return true;
    }
}
