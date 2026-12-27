/*
 * Alternative solution by qwen4-multilingual (LeetCode 76. minimum-window-substring).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a228dc6fferODdJHDLjljzCd (LC76 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 76: минимальное окно в s, содержащее все символы t (с учётом дубликатов).
    // Идея скользящего окна: расширяем правую границу, пока не набран полный набор;
    // затем сжимаем слева, запоминая самое короткое полное окно.
    public String minWindow(String s, String t) {
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int required = t.length(); // сколько всего символов ещё "не сформировано"
        int formed = 0;            // сколько символов уже набрано (с дубликатами)
        int left = 0, bestLen = Integer.MAX_VALUE, bestStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need[c] > 0) formed++;
            need[c]--; // "нужно" может уйти в минус — лишние символы окна
            while (formed == required) { // окно полное — пробуем сжать слева
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char lc = s.charAt(left++);
                need[lc]++;
                if (need[lc] > 0) formed--; // вынесли нужный символ — окно снова неполное
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
    // Сложность: время O(|s| + |t|), память O(1) — фиксированный массив на 128 символов.
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Скомпилировано и проверено: `"ADOBECODEBANC"/"ABC" → "BANC"`, `"a"/"a" → "a"`, `"a"/"aa" → ""`.
 *
 *
 *
 * Резюме: классическое скользящее окно (два указателя) с массивом `need[128]` и счётчиками `required`/`formed`. Правая граница расширяется до выполнения условия, левая сжимается для поиска минимума. Сложность O(|s|+|t|) по времени, O(1) по памяти. Использована известная техника (стандартный паттерн sliding window), без подглядываний.
 */
