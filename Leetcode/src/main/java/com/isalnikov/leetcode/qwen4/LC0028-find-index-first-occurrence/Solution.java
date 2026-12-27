/*
 * Alternative solution by qwen4-multilingual (LeetCode 28. find-index-first-occurrence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a8c5f83ffeju3EC3q3ZTAwyz (LC28 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 28: найти в строке haystack первое вхождение needle, иначе -1.
    // Идея: алгоритм Кнута-Морриса-Пратта. Префикс-функция needle показывает,
    // на сколько символов можно сдвинуть образец при несовпадении,
    // поэтому курсор по haystack никогда не откатывается назад.
    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        if (m == 0) return 0;
        if (m > n) return -1;

        // Префикс-функция: lps[i] — длина самого длинного
        // собственного префикса needle[0..i], который также суффикс.
        int[] lps = new int[m];
        for (int i = 1, len = 0; i < m; ) {
            if (needle.charAt(i) == needle.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1]; // откат по префикс-функции
            } else {
                lps[i++] = 0;
            }
        }

        // Поиск: i — по haystack, j — по needle.
        for (int i = 0, j = 0; i < n; ) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == m) return i - m; // полное совпадение
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return -1;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Итог (кратко):**
 * - Применён классический алгоритм Кнута–Морриса–Пратта: префикс-функция образца + линейный проход по тексту без откатов.
 * - Сложность: O(n + m) по времени, O(m) по памяти — оптимально для задачи.
 * - Встроенный `indexOf` не использовался; это известная техника, не подглядывал.
 */
