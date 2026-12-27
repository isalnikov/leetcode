/**
 * LeetCode 283 — Move Zeroes (Easy).
 * https://leetcode.com/problems/move-zeroes/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MoveZeroes {

    /**
     * Задача: нули в конец, порядок ненулевых сохранить, in-place.
     *
     * Инсайт (два указателя): fast сканирует; при nums[fast]!=0 меняем с nums[slow], slow++.
     *
     * Время O(n), память O(1).
     */
    public void moveZeroes(int[] nums) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                int tmp = nums[slow]; nums[slow] = nums[fast]; nums[fast] = tmp;
                slow++;
            }
        }
    }
}
