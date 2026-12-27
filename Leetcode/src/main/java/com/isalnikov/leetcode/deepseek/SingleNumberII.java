/**
 * LeetCode 137 — Single Number II (Medium).
 * https://leetcode.com/problems/single-number-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SingleNumberII {

    /**
     * Задача: каждый элемент встречается трижды, один — единственный раз; найти его.
     *
     * Инсайт (битовый автомат mod 3): две переменные ones/twos переводят каждый бит
     * по циклу 0→1→2→0; тройки «сгорают», в ones остаётся одиночный элемент.
     *
     * Время O(32·n), память O(1).
     */
    public int singleNumber(int[] nums) {
        int ones = 0, twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }
        return ones;
    }
}
