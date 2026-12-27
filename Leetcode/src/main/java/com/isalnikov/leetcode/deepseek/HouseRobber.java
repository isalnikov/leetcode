/**
 * LeetCode 198 — House Robber (Medium).
 * https://leetcode.com/problems/house-robber/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class HouseRobber {

    /**
     * Задача: максимизировать добычу, нельзя грабить два соседних дома.
     *
     * Инсайт (ДП): cur = max(prev1, prev2 + nums[i]); две скользящие переменные.
     *
     * Время O(n), память O(1).
     */
    public int rob(int[] nums) {
        int prev2 = 0, prev1 = 0;
        for (int x : nums) {
            int cur = Math.max(prev1, prev2 + x);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}
