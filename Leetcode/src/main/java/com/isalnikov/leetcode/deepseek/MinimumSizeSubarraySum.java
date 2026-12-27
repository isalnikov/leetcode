/**
 * LeetCode 209 — Minimum Size Subarray Sum (Medium).
 * https://leetcode.com/problems/minimum-size-subarray-sum/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumSizeSubarraySum {

    /**
     * Задача: минимальная длина непрерывного подмассива с суммой >= target (иначе 0).
     *
     * Инсайт (скользящее окно): числа положительны → сумма монотонна; расширяем справа,
     * сжимаем слева пока сумма >= target.
     *
     * Время O(n), память O(1).
     */
    public int minSubArrayLen(int target, int[] nums) {
        int minLen = Integer.MAX_VALUE, sum = 0, left = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left++];
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
