/**
 * LeetCode 290 — Word Pattern (Easy).
 * https://leetcode.com/problems/word-pattern/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class WordPattern {

    /**
     * Задача: следует ли s шаблону pattern (биекция символ<->слово).
     *
     * Инсайт (две HashMap): char->word и word->char; проверка в обе стороны;
     * сначала сравнение числа слов и длины pattern.
     *
     * Время O(n), память O(n).
     */
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) return false;
        Map<Character, String> charToWord = new HashMap<>();
        Map<String, Character> wordToChar = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];
            if (charToWord.containsKey(c)) { if (!charToWord.get(c).equals(w)) return false; }
            else charToWord.put(c, w);
            if (wordToChar.containsKey(w)) { if (!wordToChar.get(w).equals(c)) return false; }
            else wordToChar.put(w, c);
        }
        return true;
    }
}
