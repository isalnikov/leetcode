/**
 * LeetCode 50 — Pow(x, n) (Medium).
 * https://leetcode.com/problems/powx-n/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode;

public class PowXN {

    /**
     * Задача: вычислить x^n.
     *
     * Инсайт: быстрое (двоичное) возведение в степень — раскладываем показатель
     * по битам, основание возводим в квадрат, в результат домножаем нужные степени.
     * n копируем в long: -Integer.MIN_VALUE не помещается в int.
     *
     * Время O(log n), память O(1).
     */
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) { x = 1.0 / x; N = -N; }
        double result = 1.0, base = x;
        while (N > 0) {
            if ((N & 1) == 1) result *= base;
            base *= base;
            N >>= 1;
        }
        return result;
    }
}
