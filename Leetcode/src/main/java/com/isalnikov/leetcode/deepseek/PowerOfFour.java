/**
 * LeetCode 342 — Power of Four (Easy).
 * https://leetcode.com/problems/power-of-four/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PowerOfFour {

    /**
     * Задача: является ли n степенью четвёрки.
     *
     * Инсайт: n>0 && ровно один бит (n&(n-1))==0 && бит на чётной позиции
     * (n & 0x55555555)!=0 — 4^k = 2^(2k).
     *
     * Время O(1), память O(1).
     */
    public boolean isPowerOfFour(int n) {
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}
