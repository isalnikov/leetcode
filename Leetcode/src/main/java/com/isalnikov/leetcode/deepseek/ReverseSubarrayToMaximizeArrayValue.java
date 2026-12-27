/**
 * LeetCode 1330 — Reverse Subarray To Maximize Array Value (Hard).
 * https://leetcode.com/problems/reverse-subarray-to-maximize-array-value/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 10, 68 + 15 000 случайных массивов n<=12 против перебора всех подотрезков.
 *
 * ЧТО: value = sum |a[i]-a[i+1]|; один раз развернуть подотрезок; максимум value.
 *
 * ПОЧЕМУ: меняются только граничные рёбра разворота; префикс/суффикс/внутренний
 * случаи; внутренний выигрыш = max(0, 2*(max min(x,y) - min max(x,y))); O(n).
 *
 * МИНИ-ПРИМЕР: [2,3,1,5,4]: base=8, maxMin=4, minMax=3 → 8+2=10;
 * [2,4,9,24,2,1,10]: base=54, maxMin=9, minMax=2 → 54+14=68.
 * Сложность: O(n) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseSubarrayToMaximizeArrayValue {

    /**
     * Префиксные/суффиксные выгоды + формула для внутреннего разворота.
     */
    public int maxValueAfterReverse(int[] nums) {
        int n = nums.length;
        long base = 0;
        long best = 0;
        int maxMin = Integer.MIN_VALUE;
        int minMax = Integer.MAX_VALUE;

        for (int i = 0; i + 1 < n; i++) {
            int x = nums[i];
            int y = nums[i + 1];
            base += Math.abs((long) x - y);
            maxMin = Math.max(maxMin, Math.min(x, y));
            minMax = Math.min(minMax, Math.max(x, y));
        }

        for (int r = 1; r <= n - 2; r++) {
            long gain = Math.abs((long) nums[0] - nums[r + 1])
                    - Math.abs((long) nums[r] - nums[r + 1]);
            if (gain > best) best = gain;
        }

        for (int l = 1; l <= n - 1; l++) {
            long gain = Math.abs((long) nums[l - 1] - nums[n - 1])
                    - Math.abs((long) nums[l - 1] - nums[l]);
            if (gain > best) best = gain;
        }

        long interior = 2L * ((long) maxMin - minMax);
        if (interior > best) best = interior;

        return (int) (base + best);
    }
}
