/**
 * LeetCode 70 — Climbing Stairs (Easy).
 * https://leetcode.com/problems/climbing-stairs/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ClimbingStairs {

    /**
     * Задача: число способов подняться на n ступеней, шагая на 1 или 2.
     *
     * Инсайт: f(n) = f(n-1) + f(n-2) (числа Фибоначчи), база f(1)=1, f(2)=2;
     * достаточно двух скользящих переменных.
     *
     * Время O(n), память O(1).
     */
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int prev = 1, cur = 2;
        for (int i = 3; i <= n; i++) { int next = prev + cur; prev = cur; cur = next; }
        return cur;
    }
}
