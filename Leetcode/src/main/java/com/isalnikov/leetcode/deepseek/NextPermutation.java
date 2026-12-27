/**
 * LeetCode 31 — Next Permutation (Medium).
 * https://leetcode.com/problems/next-permutation/
 * Accepted (Java). Выбрано арбитром GhostLine.
 */
package com.isalnikov.leetcode.deepseek;

public class NextPermutation {

    /**
     * Задача: следующая лексикографически большая перестановка, in-place, O(1) памяти.
     * Если её нет — привести к возрастанию.
     *
     * Инсайт (3 шага): 1) найти пивот — первый спуск справа (nums[i]<nums[i+1]);
     * 2) поменять пивот с самым правым nums[j]>nums[i]; 3) развернуть суффикс i+1.. .
     * Без пивота разворот всего массива даёт возрастающий порядок.
     *
     * Время O(n), память O(1).
     */
    public void nextPermutation(int[] nums) {
        int n = nums.length, i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;          // 1) пивот
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) j--;                    // 2) минимальный больший справа
            int t = nums[i]; nums[i] = nums[j]; nums[j] = t;
        }
        for (int l = i + 1, r = n - 1; l < r; l++, r--) {      // 3) разворот суффикса
            int t = nums[l]; nums[l] = nums[r]; nums[r] = t;
        }
    }
}
