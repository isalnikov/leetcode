/**
 * LeetCode 377 — Combination Sum IV (Medium).
 * https://leetcode.com/problems/combination-sum-iv/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class CombinationSumIV {

    /**
     * Задача: число УПОРЯДОЧЕННЫХ композиций из nums с суммой target
     * (перестановки считаются разными).
     *
     * Инсайт (DP): dp[0]=1; внешний цикл по t, внутренний по nums
     * (порядок циклов = упорядоченный подсчёт).
     *
     * Время O(target*len), память O(target).
     */
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int t = 1; t <= target; t++) {
            for (int num : nums) {
                if (num <= t) dp[t] += dp[t - num];
            }
        }
        return dp[target];
    }
}
