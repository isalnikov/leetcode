/**
 * LeetCode 89 — Gray Code (Medium).
 * https://leetcode.com/problems/gray-code/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class GrayCode {

    /**
     * Задача: вернуть n-битный код Грея (начинается с 0, соседние отличаются одним битом).
     *
     * Инсайт: прямая формула gray(i) = i ^ (i >> 1) для i = 0..2^n-1 даёт корректную
     * последовательность и покрывает все значения 0..2^n-1.
     *
     * Время O(2^n), память O(2^n) под результат.
     */
    public List<Integer> grayCode(int n) {
        int total = 1 << n;
        List<Integer> res = new ArrayList<>(total);
        for (int i = 0; i < total; i++) res.add(i ^ (i >> 1));
        return res;
    }
}
