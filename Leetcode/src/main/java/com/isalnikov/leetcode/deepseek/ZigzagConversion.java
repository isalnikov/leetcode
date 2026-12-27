/**
 * LeetCode 6 — Zigzag Conversion (Medium).
 * https://leetcode.com/problems/zigzag-conversion/
 * Accepted (Java). Решение выбрано арбитром GhostLine из двух моделей.
 */
package com.isalnikov.leetcode.deepseek;

public class ZigzagConversion {

    /**
     * Задача: записать строку s «зигзагом» по numRows строкам и прочитать построчно.
     *
     * Идея/инсайт: движение символов периодично, длина цикла cycle = 2*(numRows-1).
     *  - крайние строки (0 и numRows-1) получают ровно один символ за цикл (шаг cycle);
     *  - средние строки получают два символа: «вертикальный» по i и «диагональный»
     *    по i + cycle - 2*row.
     * Поэтому можно не симулировать, а прямо собирать индексы по строкам.
     *
     * Время O(n), память O(n). Техника стандартная (индексная арифметика зигзага).
     */
    public String convert(String s, int numRows) {
        int n = s.length();
        // Одна строка или строк больше, чем символов — зигзага фактически нет.
        if (numRows == 1 || numRows >= n) return s;

        StringBuilder sb = new StringBuilder(n);
        int cycle = 2 * (numRows - 1);

        for (int row = 0; row < numRows; row++) {
            for (int i = row; i < n; i += cycle) {
                sb.append(s.charAt(i));            // вертикальный символ
                int second = i + cycle - 2 * row;  // диагональный (только средние строки)
                if (row != 0 && row != numRows - 1 && second < n) sb.append(s.charAt(second));
            }
        }
        return sb.toString();
    }
}
