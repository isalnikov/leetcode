/**
 * LeetCode 304 — Range Sum Query 2D - Immutable (Medium).
 * https://leetcode.com/problems/range-sum-query-2d-immutable/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RangeSumQuery2DImmutable {

    private final int[][] pre;

    /**
     * Задача: сумма прямоугольника matrix[row1..row2][col1..col2] за O(1).
     *
     * Инсайт (2D префиксы): pre[i+1][j+1]=matrix[i][j]+pre[i][j+1]+pre[i+1][j]-pre[i][j];
     * запрос = включение-исключение по 4 углам.
     *
     * Конструкция O(m*n), запрос O(1).
     */
    public RangeSumQuery2DImmutable(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        pre = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                pre[i + 1][j + 1] = matrix[i][j] + pre[i][j + 1] + pre[i + 1][j] - pre[i][j];
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        return pre[row2 + 1][col2 + 1] - pre[row1][col2 + 1] - pre[row2 + 1][col1] + pre[row1][col1];
    }
}
