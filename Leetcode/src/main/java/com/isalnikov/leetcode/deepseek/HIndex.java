/**
 * LeetCode 274 — H-Index (Medium).
 * https://leetcode.com/problems/h-index/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class HIndex {

    /**
     * Задача: H-индекс (макс h, что есть >= h статей с >= h цитатами).
     *
     * Инсайт (подсчёт + суффикс): count[c] срезка до n; h=n..0, первое papers>=h.
     *
     * Время O(n), память O(n).
     */
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] count = new int[n + 1];
        for (int c : citations) {
            if (c >= n) count[n]++;
            else count[c]++;
        }
        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += count[h];
            if (papers >= h) return h;
        }
        return 0;
    }
}
