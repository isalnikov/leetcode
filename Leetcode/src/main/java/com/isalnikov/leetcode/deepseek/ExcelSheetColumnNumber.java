/**
 * LeetCode 171 — Excel Sheet Column Number (Easy).
 * https://leetcode.com/problems/excel-sheet-column-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ExcelSheetColumnNumber {

    /**
     * Задача: заголовок столбца → его номер (A=1, AA=27).
     *
     * Инсайт (позиционная база 26, цифры 1..26): result = result*26 + (c-'A'+1).
     *
     * Время O(n), память O(1).
     */
    public int titleToNumber(String columnTitle) {
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            result = result * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return result;
    }
}
