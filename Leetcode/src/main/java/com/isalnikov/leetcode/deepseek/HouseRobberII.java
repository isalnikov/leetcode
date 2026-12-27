/**
 * LeetCode 213 — House Robber II (Medium).
 * https://leetcode.com/problems/house-robber-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class HouseRobberII {

    /**
     * Задача: дома по кругу; нельзя двух соседних; максимизировать сумму.
     *
     * Инсайт: первый и последний не могут быть ограблены вместе → два линейных
     * прогона [0..n-2] и [1..n-1], каждый — классический DP (prev2, prev1).
     *
     * Время O(n), память O(1).
     */
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        return Math.max(robLinear(nums, 0, n - 2), robLinear(nums, 1, n - 1));
    }

    private int robLinear(int[] nums, int lo, int hi) {
        int prev2 = 0, prev1 = 0;
        for (int i = lo; i <= hi; i++) {
            int cur = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}
