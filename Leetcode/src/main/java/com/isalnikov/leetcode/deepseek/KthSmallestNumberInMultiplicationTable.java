/**
 * LeetCode 668 — Kth Smallest Number in Multiplication Table (Hard).
 * https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * исчерпывающе m,n<=12 все k (6084 OK); 30000x30000 ~4.5 мс.
 *
 * ЧТО: k-й наименьший элемент таблицы умножения m x n (i*j).
 *
 * ПОЧЕМУ: бинарный поиск по значению x: наименьшее x с countLE(x) >= k;
 * countLE(x) = sum_{i=1..m} min(n, x/i); монотонно. Итерируем по меньшей
 * размерности, останавливаемся при i > x. O(min(m,n)*log(mn)), память O(1).
 *
 * МИНИ-ПРИМЕР m=3,n=3,k=5: таблица 1,2,2,3,3,4,6,6,9 → 3 (бинарный поиск:
 *   mid=5: count=6 → hi=5; mid=3: count=5 → hi=3; mid=2: count=3 → lo=3).
 */
package com.isalnikov.leetcode.deepseek;

public class KthSmallestNumberInMultiplicationTable {

    /**
     * Задача: k-й наименьший элемент таблицы умножения m x n.
     */
    public int findKthNumber(int m, int n, int k) {
        if (m > n) {
            int tmp = m;
            m = n;
            n = tmp;
        }
        int lo = 1;
        int hi = m * n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countLE(m, n, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private long countLE(int m, int n, int x) {
        long count = 0;
        int limit = Math.min(m, x);
        for (int i = 1; i <= limit; i++) {
            count += Math.min(n, x / i);
        }
        return count;
    }
}
