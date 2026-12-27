/**
 * LeetCode 73 — Set Matrix Zeroes (Medium).
 * https://leetcode.com/problems/set-matrix-zeroes/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SetMatrixZeroes {

    /**
     * Задача: если элемент матрицы равен 0, обнулить всю его строку и столбец, in-place.
     *
     * Инсайт (O(1) память): используем первую строку и первый столбец как маркеры
     * (matrix[i][0], matrix[0][j]); их собственное зануление храним в двух флагах,
     * снятых до простановки маркеров.
     *
     * Время O(m*n), дополнительная память O(1).
     */
    public void setZeroes(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean rowZero = false, colZero = false;
        for (int j = 0; j < n; j++) if (matrix[0][j] == 0) { rowZero = true; break; }
        for (int i = 0; i < m; i++) if (matrix[i][0] == 0) { colZero = true; break; }
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                if (matrix[i][j] == 0) { matrix[i][0] = 0; matrix[0][j] = 0; }
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                if (matrix[i][0] == 0 || matrix[0][j] == 0) matrix[i][j] = 0;
        if (rowZero) for (int j = 0; j < n; j++) matrix[0][j] = 0;
        if (colZero) for (int i = 0; i < m; i++) matrix[i][0] = 0;
    }
}
