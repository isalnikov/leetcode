/**
 * LeetCode 260 — Single Number III (Medium).
 * https://leetcode.com/problems/single-number-iii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SingleNumberIII {

    /**
     * Задача: два элемента встречаются один раз, остальные дважды.
     *
     * Инсайт (XOR + младший бит): x = a^b; diffBit = x & (-x); делим по биту,
     * XOR каждой группы → два одиночки.
     *
     * Время O(n), память O(1).
     */
    public int[] singleNumber(int[] nums) {
        int x = 0;
        for (int n : nums) x ^= n;
        int diffBit = x & (-x);
        int a = 0, b = 0;
        for (int n : nums) {
            if ((n & diffBit) != 0) a ^= n;
            else b ^= n;
        }
        return new int[]{a, b};
    }
}
