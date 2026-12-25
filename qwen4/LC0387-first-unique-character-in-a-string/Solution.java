/*
 * Alternative solution by qwen4-multilingual (LeetCode 387. first-unique-character-in-a-string).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56ad6cb6ffeRpHLVeAX9SxOd9 (LC387 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: найти индекс первого неповторяющегося символа в строке,
    // либо -1, если все символы повторяются.
    public int firstUniqChar(String s) {
        // Идея в два прохода: сначала считаем частоту каждого символа
        // в массиве из 26 ячеек, затем идём слева направо и возвращаем
        // индекс первого символа с частотой 1.
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (cnt[s.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
        // Сложность: время O(n), память O(1) — фиксированные 26 ячеек.
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический подсчёт частот — два прохода по строке с массивом из 26 счётчиков.
 * Время O(n), память O(1).
 * Техника известная (счётчики символов), ничего не подсматривал.
 * Метод назван `firstUniqChar` как требовалось, код компилируется как есть.
 */
