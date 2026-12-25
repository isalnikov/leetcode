/*
 * Alternative solution by qwen4-multilingual (LeetCode 392. is-subsequence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56a47b1cffeHhdrBFUdUPGcul (LC392 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача: проверить, является ли s подпоследовательностью t
// (символы s встречаются в t по порядку, не обязательно непрерывно).
//
// Идея двух указателей: один указатель i идёт по s, второй j — по t.
// idём по t; каждый раз, когда символ t[j] совпадает с s[i],
// продвигаем i. Если совпал весь s (i == s.length()), — подпоследовательность.
//
// Сложность: время O(|t|), память O(1).
class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0;
        for (int j = 0; j < t.length() && i < s.length(); j++) {
            if (t.charAt(j) == s.charAt(i)) {
                i++;
            }
        }
        return i == s.length();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: два указателя — `j` проходит по `t` один раз, `i` двигается по `s` при совпадении символов. Пустая строка `s` сразу даёт `i == s.length() == 0` → `true`.
 * - Время: O(|t|), память: O(1).
 * - Стандартная техника «два указателя», без подглядываний; альтернатива с бинарным поиском по индексам здесь не нужна при таких ограничениях.
 */
