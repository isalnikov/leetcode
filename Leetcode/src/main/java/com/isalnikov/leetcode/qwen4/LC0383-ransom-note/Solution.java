/*
 * Alternative solution by qwen4-multilingual (LeetCode 383. ransom-note).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56b44d8cffeU6DkeQ9B6oI1nf (LC383 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// LeetCode 383 — «Залог за выкуп» (Ransom Note)
// Нужно определить, можно ли из букв строки magazine собрать все буквы строки ransomNote,
// где каждая буква magazine используется не более одного раза.
//
// Идея (метод «счёта»/подсчёта): для 26 строчных латинских букв достаточно массива из 26 счётчиков.
// 1) Проходим по magazine и увеличиваем счётчик каждой буквы.
// 2) Проходим по ransomNote и уменьшаем счётчик нужной буквы;
//    если счётчик стал < 0 — букв в журнале не хватает, возвращаем false.
//    (Если бы длина ransomNote заведомо не превышала magazine, хватило бы проверки знака
//    после уменьшения — это и есть инсайт задачи.)
//
// Сложность: время O(n + m), где n = |ransomNote|, m = |magazine|;
// память O(1) — фиксированный массив из 26 элементов.
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        // Счётчики вхождений каждой буквы из журнала.
        int[] cnt = new int[26];
        // Подсчёт букв в magazine.
        for (int i = 0; i < magazine.length(); i++) {
            cnt[magazine.charAt(i) - 'a']++;
        }
        // «Расходуем» буквы для ransomNote; не хватает — сразу false.
        for (int i = 0; i < ransomNote.length(); i++) {
            if (--cnt[ransomNote.charAt(i) - 'a'] < 0) {
                return false;
            }
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (по-русски):**
 * - Классический подход — массив счётчиков из 26 элементов для строчных латинских букв.
 * - Время: O(n + m) — два линейных прохода; память: O(1).
 * - HashMap не нужен: алфавит фиксирован, массив быстрее и экономнее.
 * - Метод — известная техника подсчёта частот (frequency counting), без подглядываний.
 */
