/**
 * LeetCode 33 — Search in Rotated Sorted Array (Medium).
 * https://leetcode.com/problems/search-in-rotated-sorted-array/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SearchInRotatedSortedArray {

    /**
     * Задача: индекс target в повёрнутом отсортированном массиве (уникальные
     * значения), иначе -1; требуется O(log n).
     *
     * Инсайт: на каждой итерации одна половина гарантированно отсортирована
     * (по nums[lo] <= nums[mid]). Проверяем, попадает ли target в границы
     * отсортированной половины, и сужаем диапазон.
     *
     * Время O(log n), память O(1).
     */
    public int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;
            if (nums[lo] <= nums[mid]) {
                if (nums[lo] <= target && target < nums[mid]) hi = mid - 1;
                else lo = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[hi]) lo = mid + 1;
                else hi = mid - 1;
            }
        }
        return -1;
    }
}
