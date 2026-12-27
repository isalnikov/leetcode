/**
 * LeetCode 393 — UTF-8 Validation (Medium).
 * https://leetcode.com/problems/utf-8-validation/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class UTF8Validation {

    /**
     * Задача: валидный ли UTF-8 массив байтов.
     *
     * Инсайт: длина по старшим битам (0x80→1, 0xC0-префикс→2, 0xE0→3, 0xF0→4);
     * продолжения 10xxxxxx: (b & 0xC0) == 0x80.
     *
     * Время O(n), память O(1).
     */
    public boolean validUtf8(int[] data) {
        int i = 0;
        while (i < data.length) {
            int b = data[i];
            int len;
            if ((b & 0x80) == 0) len = 1;
            else if ((b & 0xE0) == 0xC0) len = 2;
            else if ((b & 0xF0) == 0xE0) len = 3;
            else if ((b & 0xF8) == 0xF0) len = 4;
            else return false;
            if (i + len > data.length) return false;
            for (int k = 1; k < len; k++) {
                if ((data[i + k] & 0xC0) != 0x80) return false;
            }
            i += len;
        }
        return true;
    }
}
