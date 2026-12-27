/**
 * LeetCode 153 — Find Minimum in Rotated Sorted Array (Medium).
 * https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FindMinimumInRotatedSortedArray {

    /**
     * Задача: минимум в повёрнутом отсортированном массиве (уникальные значения), O(log n).
     *
     * Инсайт (бинарный поиск): nums[mid] > nums[hi] → минимум справа (lo=mid+1),
     * иначе минимум слева или в mid (hi=mid); в конце nums[lo].
     *
     * Время O(log n), память O(1).
     */
    public int findMin(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) lo = mid + 1;
            else hi = mid;
        }
        return nums[lo];
    }
}
