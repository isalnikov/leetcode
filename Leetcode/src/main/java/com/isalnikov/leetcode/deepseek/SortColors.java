/**
 * LeetCode 75 — Sort Colors (Medium).
 * https://leetcode.com/problems/sort-colors/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SortColors {

    /**
     * Задача: отсортировать массив из 0,1,2 на месте.
     *
     * Инсайт (голландский флаг, 3 указателя): lo — граница нулей, mid — текущий,
     * hi — граница двоек; 0 → swap(lo,mid) lo++/mid++, 2 → swap(mid,hi) hi--,
     * 1 → mid++.
     *
     * Время O(n), память O(1).
     */
    public void sortColors(int[] nums) {
        int lo = 0, mid = 0, hi = nums.length - 1;
        while (mid <= hi) {
            if (nums[mid] == 0) {
                int t = nums[lo]; nums[lo] = nums[mid]; nums[mid] = t; lo++; mid++;
            } else if (nums[mid] == 2) {
                int t = nums[mid]; nums[mid] = nums[hi]; nums[hi] = t; hi--;
            } else {
                mid++;
            }
        }
    }
}
