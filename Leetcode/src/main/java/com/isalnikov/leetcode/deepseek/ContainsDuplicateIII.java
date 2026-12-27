/**
 * LeetCode 220 — Contains Duplicate III (Medium).
 * https://leetcode.com/problems/contains-duplicate-iii/
 * Accepted (Java). Арбитр: local-deepseek (TreeSet-окно, long-safe).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.TreeSet;

public class ContainsDuplicateIII {

    /**
     * Задача: |i-j| <= indexDiff и |nums[i]-nums[j]| <= valueDiff.
     *
     * Инсайт (скользящее окно TreeSet): ближайшие кандидаты — floor/ceiling;
     * разница в long (защита от переполнения при valueDiff = MAX_VALUE).
     *
     * Время O(n log k), память O(k).
     */
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> window = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            long x = nums[i];
            Long lo = window.floor(x);
            if (lo != null && x - lo <= valueDiff) return true;
            Long hi = window.ceiling(x);
            if (hi != null && hi - x <= valueDiff) return true;
            window.add(x);
            if (i >= indexDiff) window.remove((long) nums[i - indexDiff]);
        }
        return false;
    }
}
