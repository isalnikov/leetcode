/**
 * LeetCode 263 — Ugly Number (Easy).
 * https://leetcode.com/problems/ugly-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class UglyNumber {

    /**
     * Задача: уродливое число (простые делители только 2, 3, 5; 1 — уродливое).
     *
     * Инсайт: делим n на 2, 3, 5 пока делится; если осталось 1 — уродливое.
     *
     * Время O(log n), память O(1).
     */
    public boolean isUgly(int n) {
        if (n <= 0) return false;
        for (int d : new int[]{2, 3, 5}) {
            while (n % d == 0) n /= d;
        }
        return n == 1;
    }
}
