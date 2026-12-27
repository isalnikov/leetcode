/**
 * LeetCode 240 — Search a 2D Matrix II (Medium).
 * https://leetcode.com/problems/search-a-2d-matrix-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SearchA2DMatrixII {

    /**
     * Задача: найти target в матрице с отсортированными строками и столбцами.
     *
     * Инсайт (лестничный поиск из правого верхнего угла): > target → влево;
     * < target → вниз; каждый шаг отбрасывает строку или столбец.
     *
     * Время O(m+n), память O(1).
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int row = 0, col = n - 1;
        while (row < m && col >= 0) {
            int val = matrix[row][col];
            if (val == target) return true;
            else if (val > target) col--;
            else row++;
        }
        return false;
    }
}
