/**
 * LeetCode 125 — Palindrome Number (Easy).
 * https://leetcode.com/problems/palindrome-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PalindromeNumber {

    /**
     * Задача: читается ли целое x одинаково в обе стороны.
     *
     * Инсайт: разворачиваем только ПРАВУЮ половину (без строк и переполнения);
     * отрицательные и оканчивающиеся на 0 (кроме 0) — не палиндромы.
     *
     * Время O(log10 x), память O(1).
     */
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        int half = 0;
        while (x > half) { half = half * 10 + x % 10; x /= 10; }
        return x == half || x == half / 10;
    }
}
