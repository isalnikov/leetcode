/**
 * LeetCode 387 — First Unique Character in a String (Easy).
 * https://leetcode.com/problems/first-unique-character-in-a-string/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FirstUniqueCharacterInAString {

    /**
     * Задача: индекс первого неповторяющегося символа (или -1).
     *
     * Инсайт: два прохода — частоты (26 счётчиков), затем первый с cnt==1.
     *
     * Время O(n), память O(1).
     */
    public int firstUniqChar(String s) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (cnt[s.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
    }
}
