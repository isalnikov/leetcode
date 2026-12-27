/**
 * LeetCode 1439 — Find the Kth Smallest Sum of a Matrix With Sorted Rows (Hard).
 * https://leetcode.com/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 7, 17, 9 + 10 000 случайных тестов m,n<=4 против полного перебора.
 *
 * ЧТО: m x n<=40, строки отсортированы; по одному элементу из строки; k-я
 * наименьшая сумма (k<=200).
 *
 * ПОЧЕМУ: храним только k наименьших сумм (отброшенная сумма с любым
 * продолжением хуже k оставшихся); для новой строки все best[i]+row[j],
 * сортировка, обрезка k; ответ best[k-1]; O(m*k*n log(k*n)).
 *
 * МИНИ-ПРИМЕР: [[1,3,11],[2,4,6]], k=5 → [3,5,5,7,7] → 7; k=9 → 17;
 * [[1,10,10],[1,4,5],[2,3,6]], k=7 → 9.
 * Сложность: O(m*k*n log(k*n)) время, O(k*n) доп. память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KthSmallestSumOfMatrixWithSortedRows {

    /**
     * Итеративное слияние с обрезкой до k наименьших сумм.
     */
    public int kthSmallest(int[][] mat, int k) {
        List<Integer> best = new ArrayList<>();
        int firstLen = Math.min(mat[0].length, k);
        for (int j = 0; j < firstLen; j++) {
            best.add(mat[0][j]);
        }
        for (int i = 1; i < mat.length; i++) {
            List<Integer> sums = new ArrayList<>(best.size() * mat[i].length);
            for (int x : best) {
                for (int y : mat[i]) {
                    sums.add(x + y);
                }
            }
            Collections.sort(sums);
            if (sums.size() > k) {
                sums = new ArrayList<>(sums.subList(0, k));
            }
            best = sums;
        }
        return best.get(k - 1);
    }
}
