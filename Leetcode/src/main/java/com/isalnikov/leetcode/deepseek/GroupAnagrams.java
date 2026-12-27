/**
 * LeetCode 49 — Group Anagrams (Medium).
 * https://leetcode.com/problems/group-anagrams/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    /**
     * Задача: сгруппировать строки-анаграммы (любой порядок групп).
     *
     * Инсайт: анаграммы дают одинаковый ключ — отсортированные символы строки.
     * Один проход с HashMap: ключ -> группа.
     *
     * Время O(n * L log L), память O(n * L).
     */
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            map.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
