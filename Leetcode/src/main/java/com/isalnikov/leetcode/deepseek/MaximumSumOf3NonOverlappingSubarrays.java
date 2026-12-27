/**
 * LeetCode 689 — Maximum Sum of 3 Non-Overlapping Subarrays (Hard).
 * https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 5000 случайных массивов против brute force — 0 расхождений.
 *
 * ЧТО: 3 непересекающихся подмассива длины k с макс. суммой; вернуть старты
 * [i1,i2,i3]; tie → лексикографически наименьший.
 *
 * ПОЧЕМУ: фиксируем среднее окно j → лучшее слева (left[j-k]) + лучшее справа
 * (right[j+k]); O(n) после sliding window + prefix/suffix best.
 * Tie-break: строгое '>' при обновлении сохраняет ранние индексы.
 *
 * МИНИ-ПРИМЕР [1,2,1,2,6,7,5,1], k=2: sum=[3,3,3,8,13,12,6];
 *   j=2: 19; j=3: 23; j=4: 22 → [0,3,5].
 */
package com.isalnikov.leetcode.deepseek;

public class MaximumSumOf3NonOverlappingSubarrays {

    /**
     * Задача: 3 непересекающихся окна длины k с максимальной суммой.
     */
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int m = n - k + 1;

        long[] sum = new long[m];
        long window = 0;
        for (int i = 0; i < k; i++) window += nums[i];
        sum[0] = window;
        for (int i = 1; i < m; i++) {
            window += nums[i + k - 1] - nums[i - 1];
            sum[i] = window;
        }

        int[] left = new int[m];
        left[0] = 0;
        for (int i = 1; i < m; i++) {
            if (sum[i] > sum[left[i - 1]]) left[i] = i;
            else left[i] = left[i - 1];
        }

        int[] right = new int[m];
        right[m - 1] = m - 1;
        for (int i = m - 2; i >= 0; i--) {
            if (sum[i] >= sum[right[i + 1]]) right[i] = i;
            else right[i] = right[i + 1];
        }

        long bestTotal = Long.MIN_VALUE;
        int bestMid = -1;
        for (int j = k; j <= n - 2 * k; j++) {
            int l = left[j - k];
            int r = right[j + k];
            long total = sum[l] + sum[j] + sum[r];
            if (total > bestTotal) {
                bestTotal = total;
                bestMid = j;
            }
        }

        return new int[] {left[bestMid - k], bestMid, right[bestMid + k]};
    }
}
