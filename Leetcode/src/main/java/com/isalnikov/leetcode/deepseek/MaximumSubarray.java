/**
 * LeetCode 53 — Maximum Subarray (Medium).
 * https://leetcode.com/problems/maximum-subarray/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MaximumSubarray {

    /**
     * Задача: максимальная сумма непрерывного подмассива.
     *
     * Инсайт (алгоритм Кадане): cur — лучшая сумма подмассива, оканчивающегося в i;
     * cur = max(nums[i], cur + nums[i]) (продлить или начать заново). best — ответ.
     *
     * Время O(n), память O(1).
     */
    public int maxSubArray(int[] nums) {
        int cur = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            best = Math.max(best, cur);
        }
        return best;
    }
}
