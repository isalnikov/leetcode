/**
 * LeetCode 59 — Spiral Matrix II (Medium).
 * https://leetcode.com/problems/spiral-matrix-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SpiralMatrixII {

    /**
     * Задача: заполнить матрицу n x n числами 1..n^2 по спирали.
     *
     * Инсайт: четыре границы (top/bottom/left/right); заполняем стороны и сжимаем;
     * проверки top<=bottom и left<=right защищают центр нечётных слоёв.
     *
     * Время O(n^2), дополнительная память O(1).
     */
    public int[][] generateMatrix(int n) {
        int[][] m = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1, v = 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) m[top][c] = v++;
            top++;
            for (int r = top; r <= bottom; r++) m[r][right] = v++;
            right--;
            if (top <= bottom) { for (int c = right; c >= left; c--) m[bottom][c] = v++; bottom--; }
            if (left <= right) { for (int r = bottom; r >= top; r--) m[r][left] = v++; left++; }
        }
        return m;
    }
}
