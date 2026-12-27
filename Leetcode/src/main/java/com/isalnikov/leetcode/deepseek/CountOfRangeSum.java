/**
 * LeetCode 327 — Count of Range Sum (Hard).
 * https://leetcode.com/problems/count-of-range-sum/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class CountOfRangeSum {

    /**
     * Задача: число подмассивов с суммой в [lower, upper].
     *
     * Инсайт: префиксные суммы (long) + merge sort; кросс-пары двумя монотонными
     * указателями (p[l] < p[j]-upper → l++; p[r] <= p[j]-lower → r++; count += r-l).
     *
     * Время O(n log n), память O(n).
     */
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] p = new long[n + 1];
        for (int i = 0; i < n; i++) p[i + 1] = p[i] + nums[i];
        long[] tmp = new long[n + 1];
        return (int) sortCount(p, tmp, 0, n + 1, lower, upper);
    }

    private long sortCount(long[] p, long[] tmp, int lo, int hi, long lower, long upper) {
        if (hi - lo <= 1) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = sortCount(p, tmp, lo, mid, lower, upper) + sortCount(p, tmp, mid, hi, lower, upper);
        int l = lo, r = lo;
        for (int j = mid; j < hi; j++) {
            while (l < mid && p[l] < p[j] - upper) l++;
            while (r < mid && p[r] <= p[j] - lower) r++;
            count += r - l;
        }
        int i = lo, j = mid, k = lo;
        while (i < mid && j < hi) tmp[k++] = p[i] <= p[j] ? p[i++] : p[j++];
        while (i < mid) tmp[k++] = p[i++];
        while (j < hi) tmp[k++] = p[j++];
        System.arraycopy(tmp, lo, p, lo, hi - lo);
        return count;
    }
}
