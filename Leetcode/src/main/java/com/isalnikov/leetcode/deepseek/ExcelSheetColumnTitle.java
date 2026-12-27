/**
 * LeetCode 168 — Excel Sheet Column Title (Easy).
 * https://leetcode.com/problems/excel-sheet-column-title/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ExcelSheetColumnTitle {

    /**
     * Задача: номер столбца → буквенный заголовок (1→"A", 28→"AB").
     *
     * Инсайт (биективная база 26): перед взятием остатка columnNumber-- (нет нуля);
     * остаток 0..25 → 'A'..'Z'; делим на 26; разворачиваем.
     *
     * Время O(log n), память O(log n).
     */
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        while (columnNumber > 0) {
            columnNumber--;
            sb.append((char) ('A' + columnNumber % 26));
            columnNumber /= 26;
        }
        return sb.reverse().toString();
    }
}
