/**
 * LeetCode 215 — Kth Largest Element in an Array (Medium).
 * https://leetcode.com/problems/kth-largest-element-in-an-array/
 * Accepted (Java). Арбитр: local-deepseek (quickselect).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Random;

public class KthLargestElementInAnArray {

    /**
     * Задача: k-й по величине элемент (без полной сортировки).
     *
     * Инсайт (quickselect): случайный опорный + разбиение; рекурсивно/итеративно
     * только одна половина. target = n - k (k-й сверху = (n-k)-й снизу).
     *
     * Среднее O(n), худшее O(n²), память O(1).
     */
    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        return quickSelect(nums, 0, nums.length - 1, target);
    }

    private int quickSelect(int[] nums, int lo, int hi, int target) {
        Random rnd = new Random();
        while (true) {
            int pivotIdx = lo + rnd.nextInt(hi - lo + 1);
            swap(nums, pivotIdx, hi);
            int pivot = nums[hi];
            int store = lo;
            for (int i = lo; i < hi; i++) {
                if (nums[i] < pivot) swap(nums, i, store++);
            }
            swap(nums, store, hi);
            if (store == target) return nums[store];
            if (store < target) lo = store + 1;
            else hi = store - 1;
        }
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
