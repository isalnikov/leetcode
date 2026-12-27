/**
 * LeetCode 11 — Container With Most Water (Medium).
 * https://leetcode.com/problems/container-with-most-water/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата — канонический two-pointer).
 */
package com.isalnikov.leetcode.deepseek;

public class ContainerWithMostWater {

    /**
     * Задача: найти две вертикали, дающие максимальную площадь (j-i)*min(h[i],h[j]).
     *
     * Инсайт (два указателя): начинаем с самого широкого контейнера (края массива).
     * Площадь ограничена меньшей стороной. Если сдвигать внутрь более высокую стенку,
     * ширина убывает, а высота не вырастет выше текущей низкой — оптимум с ней уже
     * не улучшить. Поэтому каждый шаг двигаем внутрь именно НИЖНЮЮ стенку.
     *
     * Время O(n), память O(1).
     */
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1, best = 0;
        while (left < right) {
            int area = (right - left) * Math.min(height[left], height[right]);
            if (area > best) best = area;
            if (height[left] < height[right]) left++;
            else right--;
        }
        return best;
    }
}
