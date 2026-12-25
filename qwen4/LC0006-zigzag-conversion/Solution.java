/*
 * Alternative solution by qwen4-multilingual (LeetCode 6. zigzag-conversion).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7aa9c87fffeymWGr3qpQjKaDt (LC6 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача «Zigzag Conversion» (LeetCode 6): строка записывается зигзагом
    // на numRows строк и читается построчно; вернуть результат чтения.
    //
    // Идея: симулируем запись — идём по символам s, поддерживая номер текущей
    // строки и направление (вниз / вверх). Период зигзага = 2*numRows - 2.
    // Собираем символы по строкам в массив StringBuilder и конкатенируем.
    public String convert(String s, int numRows) {
        // Крайние случаи: одна строка — зигзага нет, менять порядок не нужно
        if (numRows == 1 || numRows >= s.length()) return s;

        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) rows[i] = new StringBuilder();

        int row = 0;          // текущая строка
        int step = 1;         // направление: +1 вниз, -1 вверх

        for (char c : s.toCharArray()) {
            rows[row].append(c);
            // Меняем направление на границах зигзага
            if (row == 0) step = 1;
            else if (row == numRows - 1) step = -1;
            row += step;
        }

        StringBuilder result = new StringBuilder(s.length());
        for (StringBuilder r : rows) result.append(r);
        return result.toString();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: классическая симуляция записи зигзага с направлением и переключением на границах; ранний выход для `numRows == 1`.
 * - Время: O(n), где n — длина строки (каждый символ обрабатывается один раз).
 * - Память: O(n) — храним все символы по строкам и итоговый результат.
 * - Это стандартное, общепринятое решение задачи; ничего не подглядывал.
 */
