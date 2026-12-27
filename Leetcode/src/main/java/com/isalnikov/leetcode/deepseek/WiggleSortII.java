/**
 * LeetCode 324 — Wiggle Sort II (Medium).
 * https://leetcode.com/problems/wiggle-sort-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Random;

public class WiggleSortII {

    /**
     * Задача: строгий wiggle nums[0]<nums[1]>nums[2]<... in-place.
     *
     * Инсайт: quickselect медиана ((n+1)/2-я по убыванию) + DNF-разбиение по
     * зигзаг-отображению newIdx(t)=(1+2t)%(n|1); >m→пики, <m→впадины, ==m→середина.
     *
     * Время O(n) (рандомизированный quickselect), память O(1).
     */
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        if (n <= 1) return;
        int m = findKthLargest(nums, (n + 1) / 2);
        int i = 0, j = 0, k = n - 1;
        while (j <= k) {
            int idx = newIdx(j, n);
            if (nums[idx] > m) { swap(nums, idx, newIdx(i, n)); i++; j++; }
            else if (nums[idx] < m) { swap(nums, idx, newIdx(k, n)); k--; }
            else j++;
        }
    }

    private int newIdx(int index, int n) { return (1 + 2 * index) % (n | 1); }

    private int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        int left = 0, right = nums.length - 1;
        Random random = new Random();
        while (left < right) {
            int pivot = nums[left + random.nextInt(right - left + 1)];
            int i = left, j = right, t = left;
            while (t <= j) {
                if (nums[t] < pivot) swap(nums, t++, i++);
                else if (nums[t] > pivot) swap(nums, t, j--);
                else t++;
            }
            if (target < i) right = i - 1;
            else if (target > j) left = j + 1;
            else return pivot;
        }
        return nums[left];
    }

    private void swap(int[] nums, int a, int b) { int tmp = nums[a]; nums[a] = nums[b]; nums[b] = tmp; }
}
