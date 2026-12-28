/**
 * LeetCode 1655 — Distribute Repeating Integers (Hard).
 * https://leetcode.com/problems/distribute-repeating-integers/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры false/true/true + 10 000 случайных тестов против backtracking.
 *
 * ЧТО: nums (<=50 уникальных), quantity (m<=10); каждый заказ — quantity[i]
 * копий одного значения; сумма по значению <= частоты; можно ли всё.
 *
 * ПОЧЕМУ: частоты + маска заказов; для каждого значения f: ndp=dp.clone(),
 * подмаски sub с sumQ[sub]<=f → ndp[mask|sub]=true; O(U*3^m).
 *
 * МИНИ-ПРИМЕР: [1,2,3,4], q=[2] → false; [1,2,3,3], q=[2] → true;
 * [1,1,2,2], q=[2,2] → true.
 * Сложность: O(U*3^m) время, O(2^m) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class DistributeRepeatingIntegers {

    public boolean canDistribute(int[] nums, int[] quantity) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int x : nums) {
            freqMap.put(x, freqMap.getOrDefault(x, 0) + 1);
        }

        int m = quantity.length;
        int full = (1 << m) - 1;
        int[] sumQ = new int[1 << m];
        for (int mask = 1; mask <= full; mask++) {
            int bit = Integer.numberOfTrailingZeros(mask);
            sumQ[mask] = sumQ[mask & (mask - 1)] + quantity[bit];
        }

        boolean[] dp = new boolean[1 << m];
        dp[0] = true;

        for (int f : freqMap.values()) {
            boolean[] ndp = dp.clone();
            for (int mask = 0; mask <= full; mask++) {
                if (!dp[mask]) continue;
                int remaining = full ^ mask;
                for (int sub = remaining; sub > 0; sub = (sub - 1) & remaining) {
                    if (sumQ[sub] <= f) {
                        ndp[mask | sub] = true;
                    }
                }
            }
            dp = ndp;
        }

        return dp[full];
    }
}
