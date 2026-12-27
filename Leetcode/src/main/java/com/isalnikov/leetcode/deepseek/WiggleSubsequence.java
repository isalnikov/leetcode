/**
 * LeetCode 376 — Wiggle Subsequence (Medium).
 * https://leetcode.com/problems/wiggle-subsequence/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class WiggleSubsequence {

    /**
     * Задача: длина наибольшей «качающейся» подпоследовательности
     * (разности строго чередуются +,-,+,...).
     *
     * Инсайт (жадно up/down): подъём → up=down+1; спад → down=up+1;
     * равенство состояния не меняет.
     *
     * Время O(n), память O(1).
     */
    public int wiggleMaxLength(int[] nums) {
        if (nums.length < 2) return nums.length;
        int up = 1, down = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) up = down + 1;
            else if (nums[i] < nums[i - 1]) down = up + 1;
        }
        return Math.max(up, down);
    }
}
