/**
 * LeetCode 42 — Trapping Rain Water (Hard).
 * https://leetcode.com/problems/trapping-rain-water/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class TrappingRainWater {

    /**
     * Задача: объём удержанной дождевой воды (ширина столбцов 1).
     *
     * Инсайт (two pointers): вода над позицией i = min(leftMax, rightMax) - h[i].
     * Сдвигаем более низкую сторону; если h[l] < h[r], справа гарантированно есть
     * столбец выше, поэтому уровень слева задаёт только leftMax (и наоборот).
     *
     * Время O(n), память O(1).
     */
    public int trap(int[] height) {
        int l = 0, r = height.length - 1, leftMax = 0, rightMax = 0, water = 0;
        while (l < r) {
            if (height[l] < height[r]) {
                if (height[l] >= leftMax) leftMax = height[l];
                else water += leftMax - height[l];
                l++;
            } else {
                if (height[r] >= rightMax) rightMax = height[r];
                else water += rightMax - height[r];
                r--;
            }
        }
        return water;
    }
}
