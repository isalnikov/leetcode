/**
 * LeetCode 54 — Spiral Matrix (Medium).
 * https://leetcode.com/problems/spiral-matrix/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {

    /**
     * Задача: элементы матрицы m x n в порядке обхода по спирали.
     *
     * Инсайт: держим четыре границы (top/bottom/left/right) и сжимаем их после
     * каждой стороны; проверки top<=bottom и left<=right защищают вырожденный слой.
     *
     * Время O(m*n), дополнительная память O(1).
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        if (matrix == null || matrix.length == 0) return res;
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) res.add(matrix[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) res.add(matrix[i][right]);
            right--;
            if (top <= bottom) { for (int j = right; j >= left; j--) res.add(matrix[bottom][j]); bottom--; }
            if (left <= right) { for (int i = bottom; i >= top; i--) res.add(matrix[i][left]); left++; }
        }
        return res;
    }
}
