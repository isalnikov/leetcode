/**
 * LeetCode 84 — Largest Rectangle in Histogram (Hard).
 * https://leetcode.com/problems/largest-rectangle-in-histogram/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class LargestRectangleInHistogram {

    /**
     * Задача: площадь наибольшего прямоугольника в гистограмме.
     *
     * Инсайт (монотонный стек): держим стек индексов с возрастающими высотами;
     * когда приходит более низкий столбец — снимаем верх и считаем площадь
     * height*(i - left - 1); часовой 0 в конце опустошает стек.
     *
     * Время O(n), память O(n).
     */
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] h = new int[n + 1];
        System.arraycopy(heights, 0, h, 0, n);
        h[n] = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && h[stack.peek()] > h[i]) {
                int height = h[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                maxArea = Math.max(maxArea, height * (i - left - 1));
            }
            stack.push(i);
        }
        return maxArea;
    }
}
