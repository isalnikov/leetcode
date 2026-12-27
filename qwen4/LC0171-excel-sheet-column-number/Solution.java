/*
 * Alternative solution by qwen4-multilingual (LeetCode 171. excel-sheet-column-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d779eb966ffe876xXm5HTOQ30Q (LC171 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int titleToNumber(String columnTitle) {
        // Задача: номер столбца в Excel по его заголовку (A=1, B=2, ..., Z=26, AA=27, AB=28, ..., ZY=701).
        // Идея: это число в 26-ичной системе счисления, где цифры 'A'..'Z' = 1..26 (без нуля).
        // Идём слева направо: каждый шаг — сдвиг на один разряд: result = result * 26 + (c - 'A' + 1).
        // Сложность: время O(n), где n = length(columnTitle) <= 5; память O(1).
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            result = result * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: стандартное решение «число в 26-ичной системе» — один проход по строке с `result = result*26 + (c-'A'+1)`.
 * Сложность: время O(n), дополнительная память O(1).
 * Это известный приём (аналог преобразования строки в число / "base conversion"), ничего не подглядывал.
 */
