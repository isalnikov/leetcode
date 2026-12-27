/**
 * LeetCode 30 — Substring with Concatenation of All Words (Hard).
 * https://leetcode.com/problems/substring-with-concatenation-of-all-words/
 * Accepted (Java). Выбрано арбитром GhostLine.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SubstringWithConcatenationOfAllWords {

    /**
     * Задача: все стартовые индексы подстрок = конкатенация всех слов (любой порядок).
     *
     * Инсайт: слова одной длины L — значит окно выравнивается по одной из L фаз
     * (смещений внутри слова). Для каждой фазы идём шагами L и держим скользящее
     * окно ровно из k слов со счётчиками; лишнее слово сдвигает left, неизвестное —
     * сбрасывает окно.
     *
     * Время O(n*L), память O(k*L).
     */
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res = new ArrayList<>();
        int n = s.length(), k = words.length;
        if (n == 0 || k == 0) return res;
        int L = words[0].length(), total = L * k;
        if (n < total) return res;

        Map<String, Integer> need = new HashMap<>();
        for (String w : words) need.merge(w, 1, Integer::sum);

        for (int off = 0; off < L; off++) {
            Map<String, Integer> win = new HashMap<>();
            int left = off, count = 0;
            for (int right = off; right + L <= n; right += L) {
                String word = s.substring(right, right + L);
                if (need.containsKey(word)) {
                    win.merge(word, 1, Integer::sum);
                    count++;
                    while (win.get(word) > need.get(word)) {       // лишнее слово
                        String lw = s.substring(left, left + L);
                        win.merge(lw, -1, Integer::sum);
                        count--;
                        left += L;
                    }
                    if (count == k) {                              // все слова на месте
                        res.add(left);
                        String lw = s.substring(left, left + L);
                        win.merge(lw, -1, Integer::sum);
                        count--;
                        left += L;
                    }
                } else {
                    win.clear();
                    count = 0;
                    left = right + L;
                }
            }
        }
        return res;
    }
}
