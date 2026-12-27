/**
 * LeetCode 303 — Range Sum Query - Immutable (Easy).
 * https://leetcode.com/problems/range-sum-query-immutable/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RangeSumQueryImmutable {

    private int[] pre;

    /**
     * Задача: сумма nums[left..right] за O(1) (неизменяемый массив).
     *
     * Инсайт (префиксные суммы): pre[i+1]=pre[i]+nums[i]; запрос = pre[right+1]-pre[left].
     *
     * Конструкция O(n), запрос O(1).
     */
    public RangeSumQueryImmutable(int[] nums) {
        int n = nums.length;
        pre = new int[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + nums[i];
    }

    public int sumRange(int left, int right) {
        return pre[right + 1] - pre[left];
    }
}
