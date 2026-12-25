/*
 * Alternative solution by qwen4-multilingual (LeetCode 393. utf-8-validation).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56a2f019ffe8mx0ypjYcYmw0T (LC393 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public boolean validUtf8(int[] data) {
        // Задача: проверить, является ли массив байтов корректной UTF-8 кодировкой.
        // Идея (state machine по длине символа): по старшим битам первого байта
        // определяем длину последовательности:
        //   0xxxxxxx      -> 1 байт   (маска 0x80 == 0)
        //   110xxxxx      -> 2 байта  (маска 0xE0 == 0xC0)
        //   1110xxxx      -> 3 байта  (маска 0xF0 == 0xE0)
        //   11110xxx      -> 4 байта  (маска 0xF8 == 0xF0)
        // Иначе (10xxxxxx или 11111xxx) — невалидный лидирующий байт.
        // Каждый продолжения-байт обязан быть 10xxxxxx: (b & 0xC0) == 0x80.
        // Сложность: время O(n), память O(1).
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

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический детерминированный state machine по маскам старших бит — длина последовательности определяется лидирующим байтом (0x80/0xE0/0xF0/0xF8), продолжения проверяются маской 0xC0 == 0x80, плюс проверка выхода за границы массива.
 * Сложность: время O(n), память O(1) — один проход, каждый байт читается ровно один раз.
 * Техника известная (стандартное решение LeetCode 393), без подглядываний — маски выведены из битовых префиксов UTF-8.
 */
