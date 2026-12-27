/**
 * LeetCode 374 — Guess Number Higher or Lower (Easy, интерактивная).
 * https://leetcode.com/problems/guess-number-higher-or-lower/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 *
 * Standalone-копия: локальный стаб GuessGame вместо интерактивного API.
 */
package com.isalnikov.leetcode.deepseek;

public class GuessNumberHigherOrLowerLC374 {

    /** Локальный стаб интерактивного API (на LC — GuessGame). */
    static class GuessGame {
        private int pick = 6;
        int guess(int num) {
            return Integer.compare(pick, num); // -1: pick<num; 0: равно; 1: pick>num
        }
    }

    /**
     * Задача: угадать число 1..n за O(log n) вызовов.
     *
     * Инсайт: бинарный поиск; guess(mid)<=0 → задуманное<=mid → hi=mid.
     */
    public static class Solution extends GuessGame {
        public int guessNumber(int n) {
            int lo = 1, hi = n;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (guess(mid) <= 0) hi = mid;
                else lo = mid + 1;
            }
            return lo;
        }
    }
}
