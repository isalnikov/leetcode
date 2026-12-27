/**
 * LeetCode 378 — Kth Smallest Element in a Sorted Matrix (Medium).
 * https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/
 * Accepted (Java).arbiter: оба кандидата унаследовали баг из ТЗ (лесенка из нижнего
 * левого угла неверна); исправлено арбитром на лестницу из ПРАВОГО ВЕРХНЕГО угла.
 */
package com.isalnikov.leetcode.deepseek;

public class KthSmallestElementInASortedMatrix {

    /**
     * Задача: k-й наименьший элемент в матрице (строки и столбцы отсортированы).
     *
     * Инсайт: бинарный поиск по ЗНАЧЕНИЮ; критерий — наименьшее v с count(<=v)>=k.
     * Подсчёт «лесенкой» из ПРАВОГО ВЕРХНЕГО угла: matrix[row][col]<=target →
     * count += col+1 (префикс строки), row++; иначе col--. (Из нижнего левого
     * угла с +j+1/вверх — НЕВЕРНО, недоподсчёт.)
     *
     * Время O(n log(range)), память O(1).
     */
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int lo = matrix[0][0], hi = matrix[n - 1][n - 1];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countLessEqual(matrix, mid) >= k) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    private int countLessEqual(int[][] matrix, int target) {
        int n = matrix.length;
        int count = 0, row = 0, col = n - 1;
        while (row < n && col >= 0) {
            if (matrix[row][col] <= target) {
                count += col + 1;
                row++;
            } else {
                col--;
            }
        }
        return count;
    }
}
