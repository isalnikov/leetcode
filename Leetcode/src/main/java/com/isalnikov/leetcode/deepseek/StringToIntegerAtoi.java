/**
 * LeetCode 8 — String to Integer (atoi) (Medium).
 * https://leetcode.com/problems/string-to-integer-atoi/
 * Accepted (Java). Выбрано арбитром GhostLine (решение без long).
 */
package com.isalnikov.leetcode.deepseek;

public class StringToIntegerAtoi {

    /**
     * Задача: реализовать atoi — пропустить пробелы, учесть знак, прочитать цифры
     * (ведущие нули отсеиваются), остановиться на первой нецифре, ограничить
     * результат диапазоном int [-2^31, 2^31-1]. Встроенный парсинг запрещён.
     *
     * Инсайт: переполнение проверяем ДО умножения — `result > (MAX - digit)/10`,
     * поэтому long не нужен. Накопление как модуль; знак применяем в конце,
     * что корректно обрабатывает и -2^31.
     *
     * Время O(n), память O(1).
     */
    public int myAtoi(String s) {
        int n = s.length(), i = 0;
        while (i < n && s.charAt(i) == ' ') i++;                 // 1) пробелы
        boolean negative = false;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) { // 2) знак
            negative = s.charAt(i) == '-';
            i++;
        }
        int result = 0;                                          // 3) цифры
        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            int digit = s.charAt(i) - '0';
            if (result > (Integer.MAX_VALUE - digit) / 10) {     // 4) кламп заранее
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result = result * 10 + digit;
            i++;
        }
        return negative ? -result : result;
    }
}
