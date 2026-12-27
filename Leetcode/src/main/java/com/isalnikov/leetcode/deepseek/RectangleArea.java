/**
 * LeetCode 223 — Rectangle Area (Medium).
 * https://leetcode.com/problems/rectangle-area/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RectangleArea {

    /**
     * Задача: площадь объединения двух осевых прямоугольников.
     *
     * Инсайт (включение-исключение): S(A) + S(B) − S(пересечение); пересечение
     * через max нижних / min верхних с обрезкой до 0; long для промежуточных.
     *
     * Время O(1), память O(1).
     */
    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        long areaA = (long) (ax2 - ax1) * (ay2 - ay1);
        long areaB = (long) (bx2 - bx1) * (by2 - by1);
        long overlapW = Math.max(0L, Math.min(ax2, bx2) - Math.max(ax1, bx1));
        long overlapH = Math.max(0L, Math.min(ay2, by2) - Math.max(ay1, by1));
        long overlap = overlapW * overlapH;
        return (int) (areaA + areaB - overlap);
    }
}
