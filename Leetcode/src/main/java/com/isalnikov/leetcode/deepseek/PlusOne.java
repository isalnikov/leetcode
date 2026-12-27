/**
 * LeetCode 66 — Plus One (Easy).
 * https://leetcode.com/problems/plus-one/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PlusOne {

    /**
     * Задача: прибавить 1 к числу, заданному массивом цифр.
     *
     * Инсайт: скан с конца; первая цифра < 9 инкрементируется с возвратом; 9 → 0
     * и перенос влево. Все девятки → новый массив [1,0,...,0].
     *
     * Время O(n), память O(1) (кроме случая всех девяток).
     */
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) { digits[i]++; return digits; }
            digits[i] = 0;
        }
        int[] res = new int[digits.length + 1];
        res[0] = 1;
        return res;
    }
}
