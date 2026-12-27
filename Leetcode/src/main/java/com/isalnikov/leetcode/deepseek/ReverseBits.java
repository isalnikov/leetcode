/**
 * LeetCode 190 — Reverse Bits (Easy).
 * https://leetcode.com/problems/reverse-bits/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseBits {

    /**
     * Задача: развернуть порядок битов 32-битного беззнакового числа.
     *
     * Инсайт: 32 итерации — result = (result << 1) | (n & 1); n >>>= 1 (беззнаковый сдвиг).
     *
     * Время O(32) = O(1), память O(1).
     */
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1);
            n >>>= 1;
        }
        return result;
    }
}
