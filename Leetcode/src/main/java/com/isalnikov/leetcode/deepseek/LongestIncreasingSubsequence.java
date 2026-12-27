/**
 * LeetCode 300 — Longest Increasing Subsequence (Medium).
 * https://leetcode.com/problems/longest-increasing-subsequence/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class LongestIncreasingSubsequence {

    /**
     * Задача: длина наибольшей СТРОГО возрастающей подпоследовательности.
     *
     * Инсайт (patience sorting): tails[i] = мин. конец подпосл. длины i+1;
     * для каждого числа — lower_bound (первый >= num), замена или расширение.
     *
     * Время O(n log n), память O(n).
     */
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int left = 0, right = size;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] >= num) right = mid;
                else left = mid + 1;
            }
            tails[left] = num;
            if (left == size) size++;
        }
        return size;
    }
}
