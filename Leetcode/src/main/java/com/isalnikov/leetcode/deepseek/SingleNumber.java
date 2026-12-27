/**
 * LeetCode 136 — Single Number (Easy).
 * https://leetcode.com/problems/single-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SingleNumber {

    /**
     * Задача: каждое число встречается дважды, одно — единственный раз; найти его.
     *
     * Инсайт: XOR всех элементов (a^a=0, 0^x=x) — пары гасятся, остаётся одиночка.
     *
     * Время O(n), память O(1).
     */
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) result ^= num;
        return result;
    }
}
