/**
 * LeetCode 493 — Reverse Pairs (Hard).
 * https://leetcode.com/problems/reverse-pairs/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 3000 случайных массивов против brute force — 0 расхождений; n=50000 — 8-17 мс.
 *
 * ЧТО: число пар (i<j) c nums[i] > 2*nums[j].
 *
 * ПОЧЕМУ: merge sort: после рекурсии половины отсортированы → сквозные пары
 * двумя указателями за O(n) (j не откатывается). long 2L*a[j] — от переполнения.
 * Итого O(n log n), память O(n).
 *
 * КАК: mergeSort: count = левая + правая; j=mid+1; для i=lo..mid: while j<=hi
 * && (long)a[i] > 2L*a[j] j++; count += j-(mid+1); затем слияние.
 *
 * МИНИ-ПРИМЕР [1,3,2,3,1] → 2: пары (1,4) и (3,4): 3 > 2*1; ответ 2.
 */
package com.isalnikov.leetcode.deepseek;

public class ReversePairs {

    /**
     * Задача: число reverse-пар (i<j, nums[i] > 2*nums[j]).
     */
    public int reversePairs(int[] nums) {
        if (nums == null || nums.length < 2) return 0;
        int[] temp = new int[nums.length];
        return (int) mergeSort(nums, temp, 0, nums.length - 1);
    }

    private long mergeSort(int[] a, int[] temp, int lo, int hi) {
        if (lo >= hi) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = mergeSort(a, temp, lo, mid)
                   + mergeSort(a, temp, mid + 1, hi);

        int j = mid + 1;
        for (int i = lo; i <= mid; i++) {
            while (j <= hi && (long) a[i] > 2L * a[j]) {
                j++;
            }
            count += j - (mid + 1);
        }

        int p = lo, q = mid + 1, k = lo;
        while (p <= mid && q <= hi) {
            temp[k++] = a[p] <= a[q] ? a[p++] : a[q++];
        }
        while (p <= mid) temp[k++] = a[p++];
        while (q <= hi) temp[k++] = a[q++];
        for (int i = lo; i <= hi; i++) a[i] = temp[i];
        return count;
    }
}
