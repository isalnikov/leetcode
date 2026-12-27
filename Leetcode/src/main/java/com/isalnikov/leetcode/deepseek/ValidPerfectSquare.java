/**
 * LeetCode 367 — Valid Perfect Square (Easy).
 * https://leetcode.com/problems/valid-perfect-square/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ValidPerfectSquare {

    /**
     * Задача: является ли num точным квадратом (без sqrt).
     *
     * Инсайт: бинарный поиск x в [1,num]; sq в long (переполнение).
     *
     * Время O(log num), память O(1).
     */
    public boolean isPerfectSquare(int num) {
        long l = 1, r = num;
        while (l <= r) {
            long mid = l + (r - l) / 2;
            long sq = mid * mid;
            if (sq == num) return true;
            else if (sq < num) l = mid + 1;
            else r = mid - 1;
        }
        return false;
    }
}
