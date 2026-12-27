/**
 * LeetCode 172 — Factorial Trailing Zeroes (Medium).
 * https://leetcode.com/problems/factorial-trailing-zeroes/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FactorialTrailingZeroes {

    /**
     * Задача: число нулей в конце n!.
     *
     * Инсайт: нули = пары (2,5); двоек в избытке → считаем степень пятёрки:
     * n/5 + n/25 + n/125 + … (итеративно n /= 5).
     *
     * Время O(log₅ n), память O(1).
     */
    public int trailingZeroes(int n) {
        int count = 0;
        while (n > 0) { n /= 5; count += n; }
        return count;
    }
}
