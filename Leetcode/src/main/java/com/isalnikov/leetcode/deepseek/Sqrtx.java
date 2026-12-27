/**
 * LeetCode 69 — Sqrt(x) (Easy).
 * https://leetcode.com/problems/sqrtx/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SqrtX {

    /**
     * Задача: floor(sqrt(x)) без встроенных sqrt/pow.
     *
     * Инсайт: бинарный поиск по ответу — наибольшее k, при котором k*k <= x;
     * mid и mid*mid берём в long, чтобы не переполнить int.
     *
     * Время O(log x), память O(1).
     */
    public int mySqrt(int x) {
        long lo = 0, hi = x;
        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            long sq = mid * mid;
            if (sq == x) return (int) mid;
            if (sq < x) lo = mid + 1;
            else hi = mid - 1;
        }
        return (int) hi;
    }
}
