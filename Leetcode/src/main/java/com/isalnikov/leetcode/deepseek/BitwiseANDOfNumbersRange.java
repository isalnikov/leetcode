/**
 * LeetCode 201 — Bitwise AND of Numbers Range (Medium).
 * https://leetcode.com/problems/bitwise-and-of-numbers-range/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BitwiseANDOfNumbersRange {

    /**
     * Задача: побитовое AND всех чисел диапазона [left, right].
     *
     * Инсайт (общий префикс): сдвигаем left и right вправо до равенства (счёт сдвигов);
     * младшие биты обнуляются в И — возвращаем общий префикс left<<shifts.
     *
     * Время O(log n), память O(1).
     */
    public int rangeBitwiseAnd(int left, int right) {
        int shifts = 0;
        while (left != right) { left >>= 1; right >>= 1; shifts++; }
        return left << shifts;
    }
}
