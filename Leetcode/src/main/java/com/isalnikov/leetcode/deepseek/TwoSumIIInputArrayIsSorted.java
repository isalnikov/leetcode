/**
 * LeetCode 167 — Two Sum II - Input Array Is Sorted (Medium).
 * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class TwoSumIIInputArrayIsSorted {

    /**
     * Задача: два числа в сумме target в отсортированном массиве; вернуть 1-индексные индексы.
     *
     * Инсайт (два указателя): lo/hi навстречу; сумма < target → lo++, > target → hi--.
     *
     * Время O(n), память O(1).
     */
    public int[] twoSum(int[] numbers, int target) {
        int lo = 0, hi = numbers.length - 1;
        while (lo < hi) {
            int sum = numbers[lo] + numbers[hi];
            if (sum == target) return new int[]{lo + 1, hi + 1};
            if (sum < target) lo++;
            else hi--;
        }
        return new int[]{-1, -1};
    }
}
