/**
 * LeetCode 162 — Find Peak Element (Medium).
 * https://leetcode.com/problems/find-peak-element/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FindPeakElement {

    /**
     * Задача: индекс любого пика (больше обоих соседей; границы = -∞).
     *
     * Инсайт (бинарный поиск по склону): nums[mid] < nums[mid+1] → пик справа (lo=mid+1),
     * иначе пик при mid или левее (hi=mid); возврат lo.
     *
     * Время O(log n), память O(1).
     */
    public int findPeakElement(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < nums[mid + 1]) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
