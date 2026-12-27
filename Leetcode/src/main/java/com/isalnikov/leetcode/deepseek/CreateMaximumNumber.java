/**
 * LeetCode 321 — Create Maximum Number (Hard).
 * https://leetcode.com/problems/create-maximum-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class CreateMaximumNumber {

    /**
     * Задача: макс. число длины k из цифр двух массивов (порядок внутри сохраняется).
     *
     * Инсайт: maxSub (монотонный стек, длина t) + merge (жадно по greater-хвостам)
     * + перебор сплита i+(k-i).
     *
     * Время O(k*(n1+n2)), память O(k).
     */
    private int[] maxSub(int[] nums, int t) {
        int[] st = new int[t];
        int top = 0, n = nums.length;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            while (top > 0 && st[top - 1] < x && (top - 1) + (n - i) >= t) top--;
            if (top < t) st[top++] = x;
        }
        return Arrays.copyOf(st, t);
    }

    private boolean greater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length) { if (a[i] != b[j]) return a[i] > b[j]; i++; j++; }
        return (a.length - i) > (b.length - j);
    }

    private int[] merge(int[] a, int[] b) {
        int i = 0, j = 0, idx = 0;
        int[] res = new int[a.length + b.length];
        while (i < a.length || j < b.length) { if (greater(a, i, b, j)) res[idx++] = a[i++]; else res[idx++] = b[j++]; }
        return res;
    }

    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] best = null;
        for (int i = Math.max(0, k - nums2.length); i <= Math.min(k, nums1.length); i++) {
            int[] cand = merge(maxSub(nums1, i), maxSub(nums2, k - i));
            if (best == null || greater(cand, 0, best, 0)) best = cand;
        }
        return best;
    }
}
