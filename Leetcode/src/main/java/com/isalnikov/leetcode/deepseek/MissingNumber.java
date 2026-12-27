/**
 * LeetCode 268 — Missing Number (Easy).
 * https://leetcode.com/problems/missing-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MissingNumber {

    /**
     * Задача: пропущенное число из диапазона 0..n.
     *
     * Инсайт: ожидаемая сумма n*(n+1)/2 минус сумма массива = пропущенное.
     *
     * Время O(n), память O(1).
     */
    public int missingNumber(int[] nums) {
        long n = nums.length;
        long expected = n * (n + 1) / 2;
        long sum = 0;
        for (int x : nums) sum += x;
        return (int) (expected - sum);
    }
}
