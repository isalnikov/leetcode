/*
 * Alternative solution by qwen4-multilingual (LeetCode 91. decode-ways).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78b6cdf9ffeC3eeYHPkBAtMid (LC91 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 91 "Decode Ways": посчитать число способов декодировать
    // строку цифр, где 1->A ... 26->Z. Если декодирование невозможно — 0.
    //
    // Идея (DP на двух скользящих переменных):
    // ways[i] = ways[i-1] (если s[i] != '0', одна цифра) 
    //             + ways[i-2] (если s[i-1..i] в диапазоне 10..26 и s[i-1] != '0', две цифры).
    // Полный массив не нужен — достаточно двух последних значений.
    // prev2 = ways[i-2], prev1 = ways[i-1]; старт: ways[-1]=1, ways[0]=s[0]!='0'.
    public int numDecodings(String s) {
        int n = s.length();
        // ways[-1] = 1 (пустая строка), ways[0] = 1 если первый символ не '0'
        int prev2 = 1;
        int prev1 = s.charAt(0) != '0' ? 1 : 0;
        for (int i = 1; i < n; i++) {
            int cur = 0;
            // одна цифра: текущий символ не '0'
            if (s.charAt(i) != '0') cur += prev1;
            // две цифры: s[i-1] != '0' и значение в 10..26
            int two = (s.charAt(i - 1) - '0') * 10 + (s.charAt(i) - '0');
            if (s.charAt(i - 1) != '0' && two >= 10 && two <= 26) cur += prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классическое DP (факториальная задача) с двумя скользящими переменными: на каждом шаге суммируем способ декодирования одной цифры (если `s[i] != '0'`) и двух цифр (если `s[i-1] != '0'` и значение в 10..26). Время — O(n), память — O(1). Использована известная техника скользящего DP, без подглядываний; крайние случаи ("06", "11106") покрываются автоматически через проверки '0'.
 */
