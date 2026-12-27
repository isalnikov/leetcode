/**
 * LeetCode 85 — Maximal Rectangle (Hard).
 * https://leetcode.com/problems/maximal-rectangle/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MaximalRectangle {

    /**
     * Задача: наибольшая прямоугольная область из '1' в бинарной матрице.
     *
     * Инсайт: по строкам копим гистограмму высот (число подряд идущих '1' вверх,
     * при '0' сброс) и для каждой строки решаем «наибольший прямоугольник в
     * гистограмме» монотонным стеком (как в задаче 84).
     *
     * Время O(rows*cols), память O(cols).
     */
    public int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int rows = matrix.length, cols = matrix[0].length;
        int[] h = new int[cols + 1];
        int[] st = new int[cols + 1];
        int best = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) h[c] = matrix[r][c] == '1' ? h[c] + 1 : 0;
            int top = -1;
            for (int c = 0; c <= cols; c++) {
                while (top >= 0 && h[st[top]] >= h[c]) {
                    int height = h[st[top--]];
                    int left = top >= 0 ? st[top] : -1;
                    best = Math.max(best, height * (c - left - 1));
                }
                st[++top] = c;
            }
        }
        return best;
    }
}
