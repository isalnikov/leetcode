/**
 * LeetCode 239 — Sliding Window Maximum (Hard).
 * https://leetcode.com/problems/sliding-window-maximum/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;

public class SlidingWindowMaximum {

    /**
     * Задача: максимум в каждом скользящем окне размера k.
     *
     * Инсайт (монотонный дек индексов): значения по индексам убывают; фронт — максимум;
     * с хвоста выбрасываем всё <= текущего, с фронта — вышедшее из окна.
     *
     * Время O(n), память O(k).
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) dq.pollLast();
            dq.addLast(i);
            if (dq.peekFirst() <= i - k) dq.pollFirst();
            if (i >= k - 1) res[i - k + 1] = nums[dq.peekFirst()];
        }
        return res;
    }
}
