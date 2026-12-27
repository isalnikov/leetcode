/**
 * LeetCode 338 — Counting Bits (Easy).
 * https://leetcode.com/problems/counting-bits/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class CountingBits {

    /**
     * Задача: число единиц в двоичной записи каждого i (0..n).
     *
     * Инсайт (битовое ДП): i>>1 отбрасывает младший бит, i&1 возвращает →
     * ans[i] = ans[i>>1] + (i&1).
     *
     * Время O(n), память O(1) сверх ответа.
     */
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
    }
}
