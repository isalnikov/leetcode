/**
 * LeetCode 307 — Range Sum Query - Mutable (Medium).
 * https://leetcode.com/problems/range-sum-query-mutable/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RangeSumQueryMutable {

    private int[] tree;
    private int[] nums;
    private int n;

    /**
     * Задача: update(index,val) + sumRange(left,right) за O(log n).
     *
     * Инсайт (дерево Фенвика): построение O(n); update — дельта вверх по i+=i&-i;
     * sumRange = prefix(right+1)-prefix(left).
     *
     * Конструктор O(n), операции O(log n).
     */
    public RangeSumQueryMutable(int[] nums) {
        this.nums = nums.clone();
        this.n = nums.length;
        this.tree = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            tree[i] += nums[i - 1];
            int j = i + (i & -i);
            if (j <= n) tree[j] += tree[i];
        }
    }

    private int prefix(int count) {
        int sum = 0;
        while (count > 0) { sum += tree[count]; count -= count & -count; }
        return sum;
    }

    public void update(int index, int val) {
        int delta = val - nums[index];
        nums[index] = val;
        for (int i = index + 1; i <= n; i += i & -i) tree[i] += delta;
    }

    public int sumRange(int left, int right) {
        return prefix(right + 1) - prefix(left);
    }
}
