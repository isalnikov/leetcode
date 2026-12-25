/*
 * Alternative solution by qwen4-multilingual (LeetCode 7. reverse-integer).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7aa71152ffe4PCQURrFBjVR75 (LC7 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: вернуть число x, записанное цифрами в обратном порядке.
    // Если результат выходит за границы 32-битного int
    // ([-2^31, 2^31-1]), вернуть 0.
    //
    // Идея переполнения: храним результат в int и ПЕРЕД каждым
    // умножением на 10 проверяем, поместится ли следующий шаг:
    //   rev >  MAX/10                 -> точно переполнение
    //   rev == MAX/10 && pop >  7     -> переполнение (MAX = ...647)
    //   rev <  MIN/10                 -> точно переполнение
    //   rev == MIN/10 && pop < -8     -> переполнение (MIN = ...648)
    // Так 64-битные типы не нужны.
    public int reverse(int x) {
        final int MAX = Integer.MAX_VALUE; // 2147483647
        final int MIN = Integer.MIN_VALUE; // -2147483648
        int rev = 0;
        while (x != 0) {
            int pop = x % 10; // последняя цифра (знак сохраняется)
            x /= 10;
            if (rev > MAX / 10 || (rev == MAX / 10 && pop > 7)) return 0;
            if (rev < MIN / 10 || (rev == MIN / 10 && pop < -8)) return 0;
            rev = rev * 10 + pop;
        }
        return rev;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме:
 * - Подход: классическое извлечение цифр через `% 10` и `/ 10` за один проход.
 * - Переполнение детектируется до умножения по границам `MAX/10` и `MIN/10` — без `long`, как требует условие.
 * - Сложность: время O(log₁₀|x|) ≈ максимум 10 итераций, память O(1).
 * - Это известная эталонная техника (leetcode-классика), без подглядываний в чужой код — решение стандартное.
 */
