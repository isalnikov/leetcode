/**
 * LeetCode 88 — Merge Sorted Array (Easy).
 * https://leetcode.com/problems/merge-sorted-array/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MergeSortedArray {

    /**
     * Задача: слить nums2 (n элементов) в nums1 (первые m валидны, хвост — нули),
     * сохранив сортировку, in-place.
     *
     * Инсайт: слияние с конца (i=m-1, j=n-1, запись k=m+n-1) — хвост nums1 служит
     * буфером, поэтому данные не затираются.
     *
     * Время O(m+n), память O(1).
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1, k = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) nums1[k--] = nums1[i--];
            else nums1[k--] = nums2[j--];
        }
        while (j >= 0) nums1[k--] = nums2[j--];
    }
}
