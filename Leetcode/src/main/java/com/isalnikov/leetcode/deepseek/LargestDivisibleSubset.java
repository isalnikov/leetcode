/**
 * LeetCode 368 — Largest Divisible Subset (Medium).
 * https://leetcode.com/problems/largest-divisible-subset/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LargestDivisibleSubset {

    /**
     * Задача: наибольшее подмножество, где каждое большее делится на меньшее.
     *
     * Инсайт: сортировка + DP (цепи) + восстановление по prev[].
     *
     * Время O(n^2), память O(n).
     */
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int[] dp = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);
        int bestIdx = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[bestIdx]) bestIdx = i;
        }
        List<Integer> res = new ArrayList<>();
        int idx = bestIdx;
        while (idx >= 0) { res.add(nums[idx]); idx = prev[idx]; }
        Collections.reverse(res);
        return res;
    }
}
