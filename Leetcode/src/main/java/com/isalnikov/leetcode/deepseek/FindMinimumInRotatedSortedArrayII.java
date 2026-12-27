/**
 * LeetCode 154 — Find Minimum in Rotated Sorted Array II (Medium).
 * https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FindMinimumInRotatedSortedArrayII {

    /**
     * Задача: минимум в повёрнутом отсортированном массиве, МОГУТ быть дубликаты.
     *
     * Инсайт (бинарный поиск): nums[mid]>nums[hi]→lo=mid+1; <→hi=mid; ==→hi--
     * (равенство не даёт информации). Среднее O(log n), худшее O(n).
     *
     * Время O(log n) в среднем, O(n) в худшем, память O(1).
     */
    public int findMin(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) lo = mid + 1;
            else if (nums[mid] < nums[hi]) hi = mid;
            else hi--;
        }
        return nums[lo];
    }
}
