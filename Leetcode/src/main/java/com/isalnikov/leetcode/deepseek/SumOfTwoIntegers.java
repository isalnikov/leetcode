/**
 * LeetCode 371 — Sum of Two Integers (Medium).
 * https://leetcode.com/problems/sum-of-two-integers/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SumOfTwoIntegers {

    /**
     * Задача: сумма a+b без операторов + и -.
     *
     * Инсайт: a^b — сумма без переноса; (a&b)<<1 — перенос; цикл до нуля.
     *
     * Время O(32), память O(1).
     */
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        return a;
    }
}
