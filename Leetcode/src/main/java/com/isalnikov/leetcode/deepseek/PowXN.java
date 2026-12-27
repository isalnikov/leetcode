/**
 * LeetCode 50 — Pow(x, n) (Medium).
 * https://leetcode.com/problems/powx-n/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PowxN {

    /**
     * Задача: вычислить x^n.
     *
     * Инсайт (бинарное возведение в степень): по битам показателя; x *= x,
     * при младшем бите 1 — result *= x. long N=n до отрицания (MIN_VALUE).
     *
     * Время O(log n), память O(1).
     */
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) { x = 1.0 / x; N = -N; }
        double result = 1.0;
        while (N > 0) {
            if ((N & 1L) == 1L) result *= x;
            x *= x;
            N >>= 1;
        }
        return result;
    }
}
