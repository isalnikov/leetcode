/**
 * LeetCode 151 — Reverse Words in a String (Medium).
 * https://leetcode.com/problems/reverse-words-in-a-string/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseWordsInAString {

    /**
     * Задача: развернуть порядок слов, убрав лишние пробелы.
     *
     * Инсайт: trim().split("\\s+") → разворот массива двумя указателями →
     * String.join(" ").
     *
     * Время O(n), память O(n).
     */
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        for (int i = 0, j = words.length - 1; i < j; i++, j--) {
            String tmp = words[i]; words[i] = words[j]; words[j] = tmp;
        }
        return String.join(" ", words);
    }
}
