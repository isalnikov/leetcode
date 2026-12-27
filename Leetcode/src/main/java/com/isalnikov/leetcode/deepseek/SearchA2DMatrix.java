/**
 * LeetCode 74 — Search a 2D Matrix (Medium).
 * https://leetcode.com/problems/search-a-2d-matrix/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SearchA2DMatrix {

    /**
     * Задача: поиск target в матрице, где каждая строка отсортирована и первое
     * число строки больше последнего числа предыдущей; O(log(m*n)).
     *
     * Инсайт: такая матрица эквивалентна одному отсортированному массиву;
     * бинарный поиск по плоскому индексу (row=mid/n, col=mid%n).
     *
     * Время O(log(m*n)), память O(1).
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length, lo = 0, hi = m * n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int val = matrix[mid / n][mid % n];
            if (val == target) return true;
            if (val < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return false;
    }
}
