/**
 * LeetCode 363 — Max Sum of Rectangle No Larger Than K (Hard).
 * https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/
 * Accepted (Java). Arbiter: оба корректны; выбран кандидат B (переиспользование colSum).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.TreeSet;

public class MaxSumOfRectangleNoLargerThanK {

    /**
     * Задача: макс. сумма непустого прямоугольника <= k.
     *
     * Инсайт: пары строк → colSum; префиксы + TreeSet.ceiling(p-k)
     * (минимальный q >= p-k → p-q <= k максимально).
     *
     * Время O(m*n*min(m,n)*log), память O(max(m,n)).
     */
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length, n = matrix[0].length;
        if (m > n) {
            int[][] t = new int[n][m];
            for (int i = 0; i < m; i++)
                for (int j = 0; j < n; j++)
                    t[j][i] = matrix[i][j];
            matrix = t;
            m = matrix.length; n = matrix[0].length;
        }
        int best = Integer.MIN_VALUE;
        int[] colSum = new int[n];
        for (int top = 0; top < m; top++) {
            Arrays.fill(colSum, 0);
            for (int bottom = top; bottom < m; bottom++) {
                for (int c = 0; c < n; c++) colSum[c] += matrix[bottom][c];
                TreeSet<Integer> set = new TreeSet<>();
                set.add(0);
                int prefix = 0;
                for (int c = 0; c < n; c++) {
                    prefix += colSum[c];
                    Integer q = set.ceiling(prefix - k);
                    if (q != null) best = Math.max(best, prefix - q);
                    set.add(prefix);
                }
            }
        }
        return best;
    }
}
