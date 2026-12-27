/**
 * LeetCode 205 — Isomorphic Strings (Easy).
 * https://leetcode.com/problems/isomorphic-strings/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class IsomorphicStrings {

    /**
     * Задача: изоморфны ли строки s и t (биекция символов).
     *
     * Инсайт: два массива отображений int[128] (s->t и t->s) — оба направления
     * дают биекцию (функциональность + инъективность).
     *
     * Время O(n), память O(1).
     */
    public boolean isIsomorphic(String s, String t) {
        int[] mapST = new int[128];
        int[] mapTS = new int[128];
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            if (mapST[a] == 0) mapST[a] = b; else if (mapST[a] != b) return false;
            if (mapTS[b] == 0) mapTS[b] = a; else if (mapTS[b] != a) return false;
        }
        return true;
    }
}
