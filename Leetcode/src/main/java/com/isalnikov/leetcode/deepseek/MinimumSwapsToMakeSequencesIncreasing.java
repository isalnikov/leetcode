/**
 * LeetCode 801 — Minimum Swaps To Make Sequences Increasing (Hard).
 * https://leetcode.com/problems/minimum-swaps-to-make-sequences-increasing/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1 и 1 + 20 000 сравнений с перебором масок 2^n (n<=10).
 *
 * ЧТО: обмен nums1[i] <-> nums2[i]; минимум обменов, чтобы оба массива
 * стали строго возрастающими.
 *
 * ПОЧЕМУ: DP по префиксу с двумя состояниями: keep (i не обменян) и
 * swap (i обменян). Переходы: same-order (nums1[i-1]<nums1[i] и
 * nums2[i-1]<nums2[i]) → keep→keep, swap→swap+1; cross-order
 * (nums2[i-1]<nums1[i] и nums1[i-1]<nums2[i]) → swap→keep, keep→swap+1.
 * Локальных сравнений достаточно из транзитивности строгого возрастания.
 *
 * МИНИ-ПРИМЕР: [1,3,5,4]/[1,2,3,7]: i=0 keep=0,swap=1; i=1 same+cross →
 *   keep=0,swap=1; i=2 same → keep=0,swap=2; i=3 cross → keep=2,swap=1 →
 *   min=1 (swap столбца 3).
 * Сложность: O(n) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumSwapsToMakeSequencesIncreasing {

    /**
     * Двухсостояниевый DP keep/swap.
     */
    public int minSwap(int[] nums1, int[] nums2) {
        int n = nums1.length;
        if (n <= 1) return 0;

        final int INF = 1_000_000_000;
        int keep = 0;
        int swap = 1;

        for (int i = 1; i < n; i++) {
            int newKeep = INF;
            int newSwap = INF;

            if (nums1[i - 1] < nums1[i] && nums2[i - 1] < nums2[i]) {
                newKeep = Math.min(newKeep, keep);
                newSwap = Math.min(newSwap, swap + 1);
            }
            if (nums2[i - 1] < nums1[i] && nums1[i - 1] < nums2[i]) {
                newKeep = Math.min(newKeep, swap);
                newSwap = Math.min(newSwap, keep + 1);
            }

            keep = newKeep;
            swap = newSwap;
        }

        return Math.min(keep, swap);
    }
}
