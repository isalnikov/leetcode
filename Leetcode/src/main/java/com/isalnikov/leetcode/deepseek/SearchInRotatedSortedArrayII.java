/**
 * LeetCode 81 — Search in Rotated Sorted Array II (Medium).
 * https://leetcode.com/problems/search-in-rotated-sorted-array-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SearchInRotatedSortedArrayII {

    /**
     * Задача: поиск target в ротированном отсортированном массиве с дубликатами.
     *
     * Инсайт: модифицированный бинарный поиск; при неоднозначности
     * nums[lo]==nums[mid]==nums[hi] сжимаем границы lo++/hi--; иначе определяем
     * отсортированную половину и отбрасываем ту, где цели нет.
     *
     * Средняя сложность O(log n), худшая O(n), память O(1).
     */
    public boolean search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return true;
            if (nums[lo] == nums[mid] && nums[mid] == nums[hi]) { lo++; hi--; }
            else if (nums[lo] <= nums[mid]) {
                if (nums[lo] <= target && target < nums[mid]) hi = mid - 1;
                else lo = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[hi]) lo = mid + 1;
                else hi = mid - 1;
            }
        }
        return false;
    }
}
