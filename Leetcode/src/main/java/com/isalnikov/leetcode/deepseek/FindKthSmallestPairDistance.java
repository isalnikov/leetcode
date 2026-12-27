/**
 * LeetCode 719 — Find K-th Smallest Pair Distance (Hard).
 * https://leetcode.com/problems/find-k-th-smallest-pair-distance/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 3000 случайных тестов против brute force — 0 расхождений; n=10000 — 2 мс.
 *
 * ЧТО: k-е наименьшее |nums[i]-nums[j]| по всем парам i<j (с кратностью).
 *
 * ПОЧЕМУ: sort; count(d) — число пар с разностью <= d — монотонна по d →
 * бинарный поиск наименьшего d с count(d) >= k. count(d) — два указателя за O(n);
 * left двигаем, пока nums[right]-nums[left] > d → count += right-left.
 *
 * МИНИ-ПРИМЕР [1,3,1], k=1: sort [1,1,3]; lo=0,hi=2; mid=1: count=1>=1 → hi=1;
 *   mid=0: count=1>=1 → hi=0 → ответ 0.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class FindKthSmallestPairDistance {

    /**
     * Задача: k-е наименьшее расстояние между парой элементов.
     */
    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        int lo = 0;
        int hi = nums[n - 1] - nums[0];

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countPairs(nums, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private int countPairs(int[] nums, int d) {
        int left = 0;
        int count = 0;
        for (int right = 0; right < nums.length; right++) {
            while (nums[right] - nums[left] > d) {
                left++;
            }
            count += right - left;
        }
        return count;
    }
}
