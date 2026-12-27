/**
 * LeetCode 1074 — Number of Submatrices That Sum to Target (Hard).
 * https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 5, 0 + 1000 случайных тестов <=8x8 против полного перебора.
 *
 * ЧТО: матрица (значения с отрицательными); число прямоугольных подматриц
 * с суммой ровно target.
 *
 * ПОЧЕМУ: фиксируем top/bottom → colSum[c] (сумма столбца по вертикали) →
 * задача 1D: число подмассивов с суммой target через префиксные суммы +
 * HashMap (ищем prefix - target). O(R^2*C), память O(C).
 *
 * МИНИ-ПРИМЕР: [[0,1,0],[1,1,1],[0,1,0]], target=0 → 4 (четыре угловых нуля);
 *   [[1,-1],[-1,1]], target=0 → 5 (2 строки + 2 столбца + вся матрица).
 * Сложность: O(R^2 * C) время, O(C) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class NumberOfSubmatricesThatSumToTarget {

    /**
     * Сжатие строк в 1D + префиксные суммы и HashMap.
     */
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int count = 0;

        for (int top = 0; top < rows; top++) {
            long[] colSum = new long[cols];
            for (int bottom = top; bottom < rows; bottom++) {
                for (int c = 0; c < cols; c++) {
                    colSum[c] += matrix[bottom][c];
                }

                Map<Long, Integer> prefixCount = new HashMap<>();
                prefixCount.put(0L, 1);
                long prefix = 0L;

                for (int c = 0; c < cols; c++) {
                    prefix += colSum[c];
                    count += prefixCount.getOrDefault(prefix - target, 0);
                    prefixCount.merge(prefix, 1, Integer::sum);
                }
            }
        }

        return count;
    }
}
