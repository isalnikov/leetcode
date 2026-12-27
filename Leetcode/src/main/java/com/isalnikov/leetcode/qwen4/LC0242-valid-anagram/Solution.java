/*
 * Alternative solution by qwen4-multilingual (LeetCode 242. valid-anagram).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76db4d3effee2wY5UwWKcdtHd (LC242 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 242: «Valid Anagram» (Easy).
// Даны строки s и t (только строчные латинские буквы, длина до 5*10^4).
// Вернуть true, если t — анаграмма s (те же символы с теми же количествами).
// Идея: посчитать частоты символов массивом int[26]: +1 для каждого символа s,
// -1 для каждого символа t. Если длины различаются — сразу false,
// иначе t — анаграмма тогда и только тогда, когда все счётчики нулевые.
// Сложность: время O(n), память O(1) (фиксированный массив из 26 ячеек).
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false; // разные длины — точно не анаграмма
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++; // увеличиваем счётчик для s
            count[t.charAt(i) - 'a']--; // уменьшаем счётчик для t
        }
        for (int c : count) {
            if (c != 0) return false; // остаток ненулевой — символы не совпали
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический приём: частотный массив `int[26]` вместо хеш-таблицы — быстрее и с O(1) памятью.
 * - Один проход: `s` инкрементирует, `t` декрементирует счётчики; проверка длин заранее.
 * - Сложность: O(n) время, O(1) память — оптимально для данной задачи.
 * - Известный стандартный паттерн, без подглядываний.
 */
