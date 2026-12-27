/**
 * LeetCode 191 — Number of 1 Bits (Easy).
 * https://leetcode.com/problems/number-of-1-bits/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class NumberOf1Bits {

    /**
     * Задача: число единичных битов в 32-битном представлении.
     *
     * Инсайт (Брайан Керниган): n &= (n-1) гасит самый младший установленный бит;
     * число итераций = число единиц.
     *
     * Время O(1) (<=32), память O(1).
     */
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }
}
