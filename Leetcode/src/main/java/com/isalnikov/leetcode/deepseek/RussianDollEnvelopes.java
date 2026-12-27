/**
 * LeetCode 354 — Russian Doll Envelopes (Hard).
 * https://leetcode.com/problems/russian-doll-envelopes/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class RussianDollEnvelopes {

    /**
     * Задача: макс. число вложенных конвертов (w<w и h<h строго).
     *
     * Инсайт: сортировка ширина ASC + при равных высота DESC; строгий LIS
     * по высотам (метод «терминалов» + lower_bound).
     *
     * Время O(n log n), память O(n).
     */
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
        int n = envelopes.length;
        int[] tails = new int[n];
        int size = 0;
        for (int[] env : envelopes) {
            int h = env[1];
            int lo = 0, hi = size;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] >= h) hi = mid;
                else lo = mid + 1;
            }
            tails[lo] = h;
            if (lo == size) size++;
        }
        return size;
    }
}
