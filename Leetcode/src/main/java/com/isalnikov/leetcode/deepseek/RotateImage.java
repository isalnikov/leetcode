/**
 * LeetCode 48 — Rotate Image (Medium).
 * https://leetcode.com/problems/rotate-image/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RotateImage {

    /**
     * Задача: повернуть матрицу n x n на 90° по часовой, in-place (без копии).
     *
     * Инсайт: поворот = транспонирование + разворот каждой строки. Транспонируем
     * только верхний треугольник (j > i), затем реверс каждой строки.
     *
     * Время O(n^2), дополнительная память O(1).
     */
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int t = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = t;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int l = 0, r = n - 1; l < r; l++, r--) {
                int t = matrix[i][l];
                matrix[i][l] = matrix[i][r];
                matrix[i][r] = t;
            }
        }
    }
}
