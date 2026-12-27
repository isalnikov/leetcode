/**
 * LeetCode 899 — Orderly Queue (Hard).
 * https://leetcode.com/problems/orderly-queue/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры "acb", "aaabc" + BFS-брутфорс 3261 строки n<=6, k<=3.
 *
 * ЧТО: операция — взять один из первых k символов и дописать в конец;
 * вернуть лексикографически минимальную достижимую строку.
 *
 * ПОЧЕМУ: при k==1 доступен только сдвиг первого символа в конец → все
 * n ротаций, берём минимум; при k>=2 можно обменять любые два соседних
 * символа (выкрутить их в начало, дважды сдвинуть первый, вернуть) →
 * достижима любая перестановка → отсортированная строка.
 *
 * МИНИ-ПРИМЕР: "cba", k=1 → ротации cba,bac,acb → "acb";
 *   "baaca", k=3 → сортировка → "aaabc".
 * Сложность: O(n^2) при k=1, O(n log n) при k>=2; память O(n).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class OrderlyQueue {

    /**
     * k==1: минимум среди ротаций; k>=2: сортировка символов.
     */
    public String orderlyQueue(String s, int k) {
        int n = s.length();
        if (k == 1) {
            String doubled = s + s;
            String best = s;
            for (int i = 1; i < n; i++) {
                String candidate = doubled.substring(i, i + n);
                if (candidate.compareTo(best) < 0) {
                    best = candidate;
                }
            }
            return best;
        }
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
