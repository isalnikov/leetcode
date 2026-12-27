/**
 * LeetCode 745 — Prefix and Suffix Search (Hard, интерактивная).
 * https://leetcode.com/problems/prefix-and-suffix-search/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 6000 random queries против brute force — OK.
 *
 * ЧТО: f(pref, suff) → максимальный индекс слова с данным префиксом и суффиксом.
 *
 * ПОЧЕМУ: предвычисление всех пар "pref#suff" → индекс; обход i по возрастанию →
 * перезапись оставляет максимальный индекс. O(n*L^2) записей (L<=7).
 *
 * МИНИ-ПРИМЕР ["apple","ape"]: f("a","e")=1; f("app","e")=0; f("a","p")=-1.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class PrefixAndSuffixSearchLC745 {

    /**
     * Задача: поиск по префиксу и суффиксу с максимальным индексом.
     */
    public static class WordFilter {
        private final Map<String, Integer> index = new HashMap<>();

        public WordFilter(String[] words) {
            for (int i = 0; i < words.length; i++) {
                String w = words[i];
                int len = w.length();
                for (int p = 1; p <= len; p++) {
                    for (int s = 1; s <= len; s++) {
                        index.put(w.substring(0, p) + "#" + w.substring(len - s), i);
                    }
                }
            }
        }

        public int f(String pref, String suff) {
            return index.getOrDefault(pref + "#" + suff, -1);
        }
    }
}
