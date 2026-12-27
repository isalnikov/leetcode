/*
 * Alternative solution by qwen4-multilingual (LeetCode 344. reverse-string).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56e17e01ffet3uTw0D8VjPT7Q (LC344 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public void reverseString(char[] s) {
        // Задача: развернуть массив символов НА МЕСТЕ (без доп. памяти).
        // Идея двух указателей: l идёт слева, r — справа;
        // меняем местами s[l] и s[r], затем сдвигаем l++ и r--.
        // Пока l < r — массив полностью перевёрнут.
        int l = 0, r = s.length - 1;
        while (l < r) {
            char t = s[l]; // временная переменная для обмена
            s[l] = s[r];
            s[r] = t;
            l++;
            r--;
        }
        // Сложность: время O(n), память O(1) — только один буфер для обмена.
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический метод двух указателей (два индекса, навстречу друг другу).
 * - За один проход меняем симметричные элементы: O(n) времени, O(1) дополнительной памяти.
 * - Навык well-known — ничего не подглядывал, стандартный паттерн для «reverse in-place».
 */
