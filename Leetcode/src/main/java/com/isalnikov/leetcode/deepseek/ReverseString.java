/**
 * LeetCode 344 — Reverse String (Easy).
 * https://leetcode.com/problems/reverse-string/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseString {

    /**
     * Задача: развернуть char[] на месте.
     *
     * Инсайт: два указателя l/r, обмен до середины.
     *
     * Время O(n), память O(1).
     */
    public void reverseString(char[] s) {
        int l = 0, r = s.length - 1;
        while (l < r) {
            char t = s[l];
            s[l] = s[r];
            s[r] = t;
            l++;
            r--;
        }
    }
}
