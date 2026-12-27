/**
 * LeetCode 446 — Arithmetic Slices II - Subsequence (Hard).
 * https://leetcode.com/problems/arithmetic-slices-ii-subsequence/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute-force по всем подмножествам (1200 массивов, n<=15) — 0 расхождений.
 *
 * ЧТО: число арифметических подпоследовательностей (наборы индексов,
 * k>=3, равные соседние разности; значения могут быть отрицательными/большими).
 *
 * ПОЧЕМУ: dp[i] = diff → число цепей длины >= 2, оканчивающихся в i;
 * пара (j,i) с diff продлевает все цепи dp[j][diff] до длины >= 3
 * (ans += count) и сама становится «семенем» длины 2 (merge count+1).
 * Разность в long (2e9 - (-2e9) = 4e9 — переполнение int).
 *
 * КАК: для каждого i: для j<i: diff=(long)nums[i]-nums[j]; count=dp[j].getOrDefault(diff,0);
 *   ans += count; dp[i].merge(diff, count+1, Integer::sum).
 * Время O(n^2), память O(n^2).
 *
 * МИНИ-ПРИМЕР [2,4,6,8,10] → 7:
 *   i=2,j=1: count=1 → ans=1 (2,4,6).
 *   i=3,j=2: diff=2, count=2 → ans=3 (+4,6,8; +2,4,6,8).
 *   i=4: j=2 diff=4 count=1 → ans=4 (+2,6,10); j=3 diff=2 count=3 → ans=7.
 * [7,7,7,7,7] (d=0): вклады 1+4+11=16.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class ArithmeticSlicesIISubsequence {

    /**
     * Задача: число арифметических подпоследовательностей (k>=3, равная разность).
     */
    public int numberOfArithmeticSlices(int[] nums) {
        long ans = 0;
        int n = nums.length;
        @SuppressWarnings("unchecked")
        Map<Long, Integer>[] dp = new HashMap[n];
        for (int i = 0; i < n; i++) {
            dp[i] = new HashMap<>();
            for (int j = 0; j < i; j++) {
                long diff = (long) nums[i] - nums[j];
                int count = dp[j].getOrDefault(diff, 0);
                ans += count;
                dp[i].merge(diff, count + 1, Integer::sum);
            }
        }
        return (int) ans;
    }
}
