/**
 * LeetCode 275 — H-Index II (Medium).
 * https://leetcode.com/problems/h-index-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class HIndexII {

    /**
     * Задача: H-индекс для отсортированного массива (O(log n)).
     *
     * Инсайт (бинарный поиск по h): последние h статей >= h цитирований ⇔ citations[n-h] >= h.
     *
     * Время O(log n), память O(1).
     */
    public int hIndex(int[] citations) {
        int n = citations.length;
        int lo = 0, hi = n;
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (citations[n - mid] >= mid) lo = mid;
            else hi = mid - 1;
        }
        return lo;
    }
}
