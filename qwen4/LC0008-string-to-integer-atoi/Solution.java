/*
 * Alternative solution by qwen4-multilingual (LeetCode 8. string-to-integer-atoi).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7aa54157ffe3OnPqLqcN6UW0W (LC8 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    /**
     * Задача 8. String to Integer (atoi).
     * Idea: one-pass scan — skip spaces, read an optional sign,
     * accumulate digits, and detect overflow *before* the next digit is added
     * (using the long type as a buffer), clamping at the 32-bit boundary.
     */
    public int myAtoi(String s) {
        int i = 0, n = s.length();

        // 1) skip leading whitespace
        while (i < n && s.charAt(i) == ' ') i++;

        // 2) optional sign
        int sign = 1;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            if (s.charAt(i) == '-') sign = -1;
            i++;
        }

        // 3) accumulate digits; leading zeros are skipped automatically
        //    (num stays 0 until the first non-zero digit)
        long num = 0;
        while (i < n) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') break;          // stop at the first non-digit
            num = num * 10 + (c - '0');

            // 4) early clamp to avoid exceeding 32-bit range
            if (sign == 1 && num > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (sign == -1 && -num < Integer.MIN_VALUE) return Integer.MIN_VALUE;

            i++;
        }

        return (int) (sign * num);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: одиночный проход — пропуск пробелов, знак, затем побитовое накопление цифр (`num = num*10 + digit`) с проверкой переполнения в `long` на каждом шаге и клампом к `[-2^31, 2^31-1]`.
 * - Встроенный парсинг (parseInt/valueOf) не использовался; переполнение детектируется до привидения к границам.
 * - Сложность: время O(n), память O(1) — оптимально для задачи.
 * - Метод классический (стандартное решение LeetCode 8), без подглядываний; ключевая идея — ранний кламп вместо пост-проверки.
 */
