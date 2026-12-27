/**
 * LeetCode 326 — Power of Three (Easy).
 * https://leetcode.com/problems/power-of-three/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PowerOfThree {

    /**
     * Задача: является ли n степенью тройки.
     *
     * Инсайт: 3^19 = 1162261467 — все её делители суть степени тройки → n>0 && 1162261467%n==0.
     *
     * Время O(1), память O(1).
     */
    public boolean isPowerOfThree(int n) {
        return n > 0 && 1162261467 % n == 0;
    }
}
