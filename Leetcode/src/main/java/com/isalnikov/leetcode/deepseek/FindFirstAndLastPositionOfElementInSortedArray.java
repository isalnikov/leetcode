/**
 * LeetCode 34 — Find First and Last Position of Element in Sorted Array (Medium).
 * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FindFirstAndLastPositionOfElementInSortedArray {

    /**
     * Задача: диапазон [first, last] индексов target в неубывающем массиве,
     * иначе [-1, -1]; требуется O(log n).
     *
     * Инсайт: два поиска lower-bound — первый индекс nums[i] >= target даёт
     * first, первый индекс nums[i] >= target+1 даёт right, откуда last = right-1.
     * Если first вне массива или nums[first] != target — возвращаем [-1,-1].
     *
     * Время O(log n), память O(1).
     */
    public int[] searchRange(int[] nums, int target) {
        int left = lowerBound(nums, target);
        int right = lowerBound(nums, target + 1);
        if (left == nums.length || nums[left] != target) return new int[]{-1, -1};
        return new int[]{left, right - 1};
    }

    // Первый индекс i, такой что nums[i] >= key (nums.length, если такого нет).
    private int lowerBound(int[] nums, int key) {
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < key) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
