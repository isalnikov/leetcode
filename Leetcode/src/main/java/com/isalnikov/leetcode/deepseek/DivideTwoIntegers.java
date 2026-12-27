/**
 * LeetCode 29 — Divide Two Integers (Medium).
 * https://leetcode.com/problems/divide-two-integers/
 * Accepted (Java). Выбрано арбитром GhostLine.
 */
package com.isalnikov.leetcode.deepseek;

public class DivideTwoIntegers {

    /**
     * Задача: разделить dividend на divisor без *, /, %. Усечение к нулю.
     * Переполнение MIN_VALUE / -1 → MAX_VALUE.
     *
     * Инсайт: поразрядное деление сдвигом (divisor << bit == divisor * 2^bit),
     * вычисления в long, чтобы Math.abs(Integer.MIN_VALUE) не переполнился.
     *
     * Время O(1) (32 итерации), память O(1).
     */
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        long dv = Math.abs((long) dividend), ds = Math.abs((long) divisor);
        boolean negative = (dividend > 0) ^ (divisor > 0);
        long result = 0;
        for (int bit = 31; bit >= 0; bit--) {
            if ((ds << bit) <= dv) {
                dv -= ds << bit;
                result += 1L << bit;
            }
        }
        return (int) (negative ? -result : result);
    }
}
