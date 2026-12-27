/**
 * LeetCode 28 — Find the Index of the First Occurrence in a String (Easy).
 * https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FindTheIndexOfTheFirstOccurrenceInAString {

    /**
     * Задача: вернуть индекс первого вхождения needle в haystack, иначе -1.
     * Встроенный indexOf запрещён — реализован алгоритм Кнута–Морриса–Пратта.
     *
     * Инсайт: префикс-функция lps позволяет при несовпадении сдвигать образец,
     * не откатывая указатель по тексту (O(n+m) вместо наивного O(n*m)).
     *
     * Время O(n+m), память O(m).
     */
    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        if (m == 0) return 0;
        int[] lps = new int[m];
        for (int i = 1, len = 0; i < m; ) {
            if (needle.charAt(i) == needle.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        for (int i = 0, j = 0; i < n; ) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                if (++j == m) return i - m;
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return -1;
    }
}
