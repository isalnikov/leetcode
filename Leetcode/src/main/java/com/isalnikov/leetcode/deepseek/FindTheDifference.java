/**
 * LeetCode 389 — Find the Difference (Easy).
 * https://leetcode.com/problems/find-the-difference/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FindTheDifference {

    /**
     * Задача: лишний символ в t (t = перестановка s + один символ).
     *
     * Инсайт: XOR всех символов s и t — пары гасятся, остаётся лишний.
     *
     * Время O(n), память O(1).
     */
    public char findTheDifference(String s, String t) {
        char res = 0;
        for (int i = 0; i < s.length(); i++) {
            res ^= s.charAt(i);
        }
        for (int i = 0; i < t.length(); i++) {
            res ^= t.charAt(i);
        }
        return res;
    }
}
