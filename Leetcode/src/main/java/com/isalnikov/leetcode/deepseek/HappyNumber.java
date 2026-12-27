/**
 * LeetCode 202 — Happy Number (Easy).
 * https://leetcode.com/problems/happy-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class HappyNumber {

    /**
     * Задача: счастливое ли число (повторенные суммы квадратов цифр → 1).
     *
     * Инсайт (Флойд): траектория детерминирована → либо 1, либо цикл;
     * «черепаха и заяц» ловит цикл за O(1) памяти.
     *
     * Время O(log n), память O(1).
     */
    public boolean isHappy(int n) {
        int slow = n, fast = n;
        do {
            slow = squareSum(slow);
            fast = squareSum(squareSum(fast));
        } while (slow != fast);
        return slow == 1;
    }

    private int squareSum(int n) {
        int sum = 0;
        while (n > 0) { int d = n % 10; sum += d * d; n /= 10; }
        return sum;
    }
}
