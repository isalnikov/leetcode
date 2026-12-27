/**
 * LeetCode 164 — Maximum Gap (Medium).
 * https://leetcode.com/problems/maximum-gap/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MaximumGap {

    /**
     * Задача: максимальный разрыв между соседними элементами в отсортированном порядке, O(n).
     *
     * Инсайт (корзины / принцип Дирихле): размер корзины = (max-min)/(n-1); храним
     * min/max каждой корзины; искомый разрыв — между соседними непустыми корзинами.
     *
     * Время O(n), память O(n).
     */
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int x : nums) { if (x < min) min = x; if (x > max) max = x; }
        if (min == max) return 0;
        int bucketSize = Math.max(1, (max - min) / (n - 1));
        int bucketCount = (max - min) / bucketSize + 1;
        int[] bMin = new int[bucketCount];
        int[] bMax = new int[bucketCount];
        Arrays.fill(bMin, Integer.MAX_VALUE);
        Arrays.fill(bMax, Integer.MIN_VALUE);
        for (int x : nums) {
            int idx = (x - min) / bucketSize;
            if (x < bMin[idx]) bMin[idx] = x;
            if (x > bMax[idx]) bMax[idx] = x;
        }
        int maxGap = 0, prevMax = bMax[0];
        for (int i = 1; i < bucketCount; i++) {
            if (bMin[i] == Integer.MAX_VALUE) continue;
            maxGap = Math.max(maxGap, bMin[i] - prevMax);
            prevMax = bMax[i];
        }
        return maxGap;
    }
}
