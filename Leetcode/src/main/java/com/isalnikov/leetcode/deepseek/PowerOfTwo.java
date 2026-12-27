/**
 * LeetCode 231 — Power of Two (Easy).
 * https://leetcode.com/problems/power-of-two/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PowerOfTwo {

    /**
     * Задача: является ли n степенью двойки.
     *
     * Инсайт (битовый трюк): у степени двойки ровно один бит → n & (n-1) == 0 при n > 0.
     *
     * Время O(1), память O(1).
     */
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
