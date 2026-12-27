/**
 * LeetCode 383 — Ransom Note (Easy).
 * https://leetcode.com/problems/ransom-note/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RansomNote {

    /**
     * Задача: можно ли собрать ransomNote из букв magazine.
     *
     * Инсайт: массив счётчиков на 26 букв; + по magazine, - по ransomNote
     * (ушёл в минус → не хватает).
     *
     * Время O(n+m), память O(1).
     */
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] cnt = new int[26];
        for (int i = 0; i < magazine.length(); i++) {
            cnt[magazine.charAt(i) - 'a']++;
        }
        for (int i = 0; i < ransomNote.length(); i++) {
            if (--cnt[ransomNote.charAt(i) - 'a'] < 0) {
                return false;
            }
        }
        return true;
    }
}
